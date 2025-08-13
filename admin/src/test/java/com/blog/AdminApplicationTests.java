package com.blog;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.blog.modules.utils.MinioUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AdminApplicationTests {

    @Autowired
    private MinioUtils minioUtils;

    @Test
    void contextLoads() {
        minioUtils.setBucketPolicy();
    }

}
