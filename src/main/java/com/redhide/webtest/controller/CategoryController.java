package com.redhide.webtest.controller;

import com.redhide.webtest.models.Category;
import com.redhide.webtest.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/category")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("{id}")
    public ResponseEntity<Category> get(@PathVariable String id) {
        return ResponseEntity.ok(categoryService.findById(Long.parseLong(id)));
    }

    @PostMapping("")
    public ResponseEntity<Category> create(@RequestParam String name) {
        Category newCategory = categoryService.add(name);
        return ResponseEntity.ok(newCategory);
    }

    @DeleteMapping("{id}/delete")
    public ResponseEntity<Boolean> delete(@PathVariable String id) {
        categoryService.delete(Long.parseLong(id));
        return ResponseEntity.ok(true);
    }
}
