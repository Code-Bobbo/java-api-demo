package com.example.demo.dto;

import lombok.Data;

/**
 * 用户查询DTO
 */
@Data
public class UserQueryDTO {

    private String username;
    private String email;
    private String realName;
    private String phone;
    private Integer status;

    // 分页参数
    private Integer page = 1;
    private Integer size = 10;

    // 排序参数
    private String sortBy = "createTime";
    private String sortDir = "desc"; // asc, desc
}

