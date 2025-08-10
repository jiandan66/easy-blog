package com.blog.modules.utils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

/**
 * 分页结果转换工具,封装转换结果通用代码
 */
public class PageResultsUtil {

    /**
     * 转换分页结果
     *
     * @param page   分页结果
     * @param tClass 转换的类型
     * @return 转换后的分页结果
     */
    public static IPage<?> ConversionResults(Page<?> page, Class tClass) {
        List<?> records = page.getRecords();
        if (CollUtil.isNotEmpty(records)) {
            return page.setRecords(BeanUtil.copyToList(records, tClass));
        }
        return page;
    }

}
