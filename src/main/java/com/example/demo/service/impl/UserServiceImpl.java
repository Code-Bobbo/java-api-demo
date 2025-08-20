package com.example.demo.service.impl;

import com.example.demo.common.enums.ResultCode;
import com.example.demo.common.exception.BusinessException;
import com.example.demo.dto.UserCreateDTO;
import com.example.demo.dto.UserQueryDTO;
import com.example.demo.dto.UserUpdateDTO;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

/**
 * 用户服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public User createUser(UserCreateDTO userCreateDTO) {
        // 检查用户名是否已存在
        if (userRepository.findByUsername(userCreateDTO.getUsername()).isPresent()) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXIST, "用户名已存在");
        }

        // 检查邮箱是否已存在
        if (userRepository.findByEmail(userCreateDTO.getEmail()).isPresent()) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXIST, "邮箱已存在");
        }

        User user = new User();
        BeanUtils.copyProperties(userCreateDTO, user);

        // 这里应该对密码进行加密，示例中简化处理
        // user.setPassword(passwordEncoder.encode(userCreateDTO.getPassword()));

        User savedUser = userRepository.save(user);
        log.info("创建用户成功，用户ID：{}", savedUser.getId());
        return savedUser;
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ResultCode.USER_NOT_EXIST, "用户不存在"));
    }

    @Override
    @Transactional
    public User updateUser(Long id, UserUpdateDTO userUpdateDTO) {
        User existingUser = getUserById(id);

        // 检查用户名是否被其他用户使用
        if (StringUtils.hasText(userUpdateDTO.getUsername()) &&
            userRepository.existsByUsernameAndIdNot(userUpdateDTO.getUsername(), id)) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXIST, "用户名已被其他用户使用");
        }

        // 检查邮箱是否被其他用户使用
        if (StringUtils.hasText(userUpdateDTO.getEmail()) &&
            userRepository.existsByEmailAndIdNot(userUpdateDTO.getEmail(), id)) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXIST, "邮箱已被其他用户使用");
        }

        // 更新非空字段
        if (StringUtils.hasText(userUpdateDTO.getUsername())) {
            existingUser.setUsername(userUpdateDTO.getUsername());
        }
        if (StringUtils.hasText(userUpdateDTO.getEmail())) {
            existingUser.setEmail(userUpdateDTO.getEmail());
        }
        if (StringUtils.hasText(userUpdateDTO.getPassword())) {
            // 这里应该对密码进行加密
            existingUser.setPassword(userUpdateDTO.getPassword());
        }
        if (StringUtils.hasText(userUpdateDTO.getRealName())) {
            existingUser.setRealName(userUpdateDTO.getRealName());
        }
        if (StringUtils.hasText(userUpdateDTO.getPhone())) {
            existingUser.setPhone(userUpdateDTO.getPhone());
        }
        if (userUpdateDTO.getStatus() != null) {
            existingUser.setStatus(userUpdateDTO.getStatus());
        }

        User updatedUser = userRepository.save(existingUser);
        log.info("更新用户成功，用户ID：{}", updatedUser.getId());
        return updatedUser;
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
        log.info("删除用户成功，用户ID：{}", id);
    }

    @Override
    public Page<User> getUsers(UserQueryDTO queryDTO) {
        // 构建分页参数
        Sort sort = Sort.by(Sort.Direction.fromString(queryDTO.getSortDir()), queryDTO.getSortBy());
        Pageable pageable = PageRequest.of(queryDTO.getPage() - 1, queryDTO.getSize(), sort);

        // 执行查询
        return userRepository.findByConditions(
                queryDTO.getUsername(),
                queryDTO.getEmail(),
                queryDTO.getRealName(),
                queryDTO.getPhone(),
                queryDTO.getStatus(),
                pageable
        );
    }

    @Override
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new BusinessException(ResultCode.USER_NOT_EXIST, "用户不存在"));
    }
}

