package com.example.demo.controller;

import com.example.demo.common.result.Result;
import com.example.demo.dto.UserCreateDTO;
import com.example.demo.dto.UserQueryDTO;
import com.example.demo.dto.UserUpdateDTO;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.Min;

/**
 * 用户控制器
 */
@Tag(name = "用户管理", description = "用户相关的API接口")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Validated
public class UserController {

    private final UserService userService;

    @Operation(summary = "创建用户", description = "创建一个新用户")
    @PostMapping
    public Result<User> createUser(@Valid @RequestBody UserCreateDTO userCreateDTO) {
        User user = userService.createUser(userCreateDTO);
        return Result.success("用户创建成功", user);
    }

    @Operation(summary = "根据ID获取用户", description = "根据用户ID获取用户详细信息")
    @GetMapping("/{id}")
    public Result<User> getUserById(
            @Parameter(description = "用户ID", required = true)
            @PathVariable @Min(value = 1, message = "用户ID必须大于0") Long id) {
        User user = userService.getUserById(id);
        return Result.success(user);
    }

    @Operation(summary = "更新用户", description = "根据用户ID更新用户信息")
    @PutMapping("/{id}")
    public Result<User> updateUser(
            @Parameter(description = "用户ID", required = true)
            @PathVariable @Min(value = 1, message = "用户ID必须大于0") Long id,
            @Valid @RequestBody UserUpdateDTO userUpdateDTO) {
        User user = userService.updateUser(id, userUpdateDTO);
        return Result.success("用户更新成功", user);
    }

    @Operation(summary = "删除用户", description = "根据用户ID删除用户")
    @DeleteMapping("/{id}")
    public Result<Void> deleteUser(
            @Parameter(description = "用户ID", required = true)
            @PathVariable @Min(value = 1, message = "用户ID必须大于0") Long id) {
        userService.deleteUser(id);
        return Result.success("用户删除成功");
    }

    @Operation(summary = "分页查询用户", description = "根据条件分页查询用户列表")
    @GetMapping
    public Result<Page<User>> getUsers(@Valid UserQueryDTO queryDTO) {
        Page<User> users = userService.getUsers(queryDTO);
        return Result.success(users);
    }

    @Operation(summary = "根据用户名获取用户", description = "根据用户名获取用户信息")
    @GetMapping("/username/{username}")
    public Result<User> getUserByUsername(
            @Parameter(description = "用户名", required = true)
            @PathVariable String username) {
        User user = userService.getUserByUsername(username);
        return Result.success(user);
    }
}

