package com.blog.modules.entity.dto;

import lombok.Data;

/**
 * @Description:
 * @Author: hwk
 * @Date: 2025-08-11 16:03
 * @Version: 1.0
 **/
@Data
public class DictDTO {
    /**
     * 字典id
     */
    private String id;
    /**
     * 字典名称
     */
    private String name;
    /**
     * 字典值
     */
    private String value;
}
