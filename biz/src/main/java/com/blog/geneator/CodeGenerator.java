package com.blog.geneator;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.model.ClassAnnotationAttributes;
import com.blog.modules.entity.base.BaseEntity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @Description:
 * @Author: hwk
 * @Date: 2025-08-06 11:41
 * @Version: 1.0
 **/
public class CodeGenerator {
    public static void main(String[] args) {
        List<String> tables = new ArrayList<>();


//        tables.add("blog_admin_record");
//        tables.add("blog_admin_user");
//        tables.add("blog_dict");
//        tables.add("blog_menu");
//        tables.add("blog_user_menu");
//        tables.add("blog_tags_article");
//        tables.add("blog_article");
//        tables.add("blog_link_exchange");
        tables.add("blog_file");

        FastAutoGenerator.create("jdbc:mysql://120.27.153.84:3306/easy_blog", "root", "hwk!@#123456")
                .globalConfig(builder -> {
                    builder.author("hwk")               //作者
                            .outputDir(System.getProperty("user.dir") + "\\biz\\src\\main\\java") //输出路径(写到java目录)
                            .disableOpenDir()
                            .enableSpringdoc()
                            .commentDate("yyyy-MM-dd");

                })
                .packageConfig(builder -> {
                    builder.parent("com.blog")
                            .moduleName("modules") //模块名称
                            .entity("entity")   //实体类名称
                            .service("service")  //service名称
                            .serviceImpl("service.impl")
                            .controller("controller")
                            .mapper("mapper")
                            .xml("mapper")
                            .pathInfo(Collections.singletonMap(OutputFile.xml, System.getProperty("user.dir") + "\\biz\\src\\main\\resources\\mapper"));
                })
                .strategyConfig(builder -> {
                    builder.addInclude(tables)
                            .addTablePrefix("blog_") //过滤表名前缀，比如p_test,我们生成的实体类名就是test
                            .serviceBuilder()   //service策略配置
                            .formatServiceFileName("%sService")
                            .formatServiceImplFileName("%sServiceImpl")

                            .entityBuilder()    //实体类策略配置
                            .enableActiveRecord()
                            .superClass(BaseEntity.class)
                            .enableLombok(new ClassAnnotationAttributes("@Data", "lombok.Data"),
                                    new ClassAnnotationAttributes("@AllArgsConstructor", "lombok.AllArgsConstructor"),
                                    new ClassAnnotationAttributes("@NoArgsConstructor", "lombok.NoArgsConstructor"),
                                    new ClassAnnotationAttributes("@EqualsAndHashCode(callSuper = true)", "lombok.EqualsAndHashCode"),
                                    new ClassAnnotationAttributes("@Builder", "lombok.Builder"))
//                            .enableTableFieldAnnotation()
                            .enableChainModel()
                            .enableTableFieldAnnotation()
                            .logicDeleteColumnName("is_del") //说明逻辑删除的是哪个字段
                            .enableTableFieldAnnotation()   //属性加上说明注解
                            .idType(IdType.ASSIGN_ID) // 主键策略
                            .enableFileOverride()
                            .formatFileName("%sEntity")// 实体名称格式化为XXXEntity


                            .controllerBuilder()    //controller配置策略
                            // 映射路径使用连字符格式，而不是驼峰
                            .enableHyphenStyle()
                            .formatFileName("%sController")
                            .enableRestStyle()   //开启RestController
                            .mapperBuilder()    //mapper配置策略
                            //生成通用的resultMap
                            .enableBaseResultMap()
                            .superClass(BaseMapper.class)   //继承哪个父类
                            .formatMapperFileName("%sMapper")
                            .enableMapperAnnotation()
                            .formatXmlFileName("%sMapper");
                })
                .execute();
    }
}

