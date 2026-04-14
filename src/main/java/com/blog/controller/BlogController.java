package com.blog.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.common.Result;
import com.blog.entity.Blog;
import com.blog.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/blog")
public class BlogController {

    @Autowired
    private BlogService blogService;

    @GetMapping("/page")
    public Result<Page<Blog>> getBlogPage(@RequestParam(required = false, defaultValue = "1") Integer pageNum,
                                            @RequestParam(required = false, defaultValue = "10") Integer pageSize,
                                            @RequestParam(required = false) Long userId) {
        Page<Blog> page = blogService.getBlogPage(pageNum, pageSize, userId);
        return Result.success(page);
    }

    @GetMapping("/{id}")
    public Result<Blog> getBlogDetail(@PathVariable Long id) {
        Blog blog = blogService.getBlogDetail(id);
        return Result.success(blog);
    }

    @PostMapping("/publish")
    public Result<Boolean> publishBlog(@RequestBody Blog blog) {
        boolean result = blogService.publishBlog(blog);
        return Result.success(result);
    }

    @PutMapping("/update")
    public Result<Boolean> updateBlog(@RequestBody Blog blog) {
        boolean result = blogService.updateBlog(blog);
        return Result.success(result);
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> deleteBlog(@PathVariable Long id,
                                        @RequestParam(required = false) Long userId) {
        boolean result = blogService.deleteBlog(id, userId);
        return Result.success(result);
    }
}
