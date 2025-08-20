package com.example.demo.service;

import com.example.demo.dto.UserCreateDTO;
import com.example.demo.dto.UserQueryDTO;
import com.example.demo.dto.UserUpdateDTO;
import com.example.demo.entity.User;
import org.springframework.data.domain.Page;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 创建用户
     */
    User createUser(UserCreateDTO userCreateDTO);

    /**
     * 根据ID获取用户
     */
    User getUserById(Long id);

    /**
     * 更新用户
     */
    User updateUser(Long id, UserUpdateDTO userUpdateDTO);

    /**
     * 删除用户
     */
    void deleteUser(Long id);

    /**
     * 分页查询用户
     */
    Page<User> getUsers(UserQueryDTO queryDTO);

    /**
     * 根据用户名获取用户
     */
    User getUserByUsername(String username);
}

