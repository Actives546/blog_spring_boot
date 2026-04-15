/**
 * 博客系统主启动类
 * 基于Spring Boot构建，负责启动整个应用
 */
package com.blog;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot应用启动核心类
 * <p>
 * {@code @SpringBootApplication} 是组合注解，包含：
 * <ul>
 *     <li>{@code @Configuration}：标记为配置类</li>
 *     <li>{@code @EnableAutoConfiguration}：启用自动配置</li>
 *     <li>{@code @ComponentScan}：组件扫描</li>
 * </ul>
 * {@code @MapperScan}：扫描MyBatis Mapper接口所在的包路径
 * </p>
 */
@SpringBootApplication
@MapperScan("com.blog.mapper")
public class BlogApplication {

    /**
     * 应用程序入口方法
     * @param args 命令行传入的参数（可选）
     */
    public static void main(String[] args) {
        SpringApplication.run(BlogApplication.class, args);
    }
}
