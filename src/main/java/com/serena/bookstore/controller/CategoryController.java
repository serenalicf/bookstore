package com.serena.bookstore.controller;

import com.serena.bookstore.core.BaseResult;
import com.serena.bookstore.core.DataResult;

import com.serena.bookstore.persistence.jpa.Category;
import com.serena.bookstore.service.jpa.CategoryJpaService;
import com.serena.bookstore.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CategoryJpaService categoryJpaService;

    @GetMapping
    public ResponseEntity<BaseResult> getAllCategories() {
        List<Category> categories = categoryJpaService.getAllCategories();
                //categoryService.getAllCategories();
        DataResult<List<Category>> result = new DataResult<>();
        result.setCode(HttpStatus.OK.value());
        result.setMsg("Success");
        result.setData(categories);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResult> getCategoryById(@PathVariable int id) {
        Optional<Category> category = categoryJpaService.getCategoryById(id);
                //categoryService.getCategoryById(id);
        if(category != null) {
            DataResult<Category> result = new DataResult<>();
            result.setCode(HttpStatus.OK.value());
            result.setMsg("Success");
            result.setData(category.get());
            return ResponseEntity.ok(result);
        } else {
            BaseResult result = new BaseResult(HttpStatus.BAD_REQUEST.value(), "Invalid Parameter");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
    }

    @GetMapping("/parent/{id}")
    public ResponseEntity<BaseResult> getCategoryByParentId(@PathVariable int id) {
        List<Category> categories = categoryJpaService.getChildrenByParent(id);
                //categoryService.getChildrenByParent(id);
        if(!categories.isEmpty()) {
            DataResult<List<Category>> result = new DataResult<>();
            result.setCode(HttpStatus.OK.value());
            result.setMsg("Success");
            result.setData(categories);
            return ResponseEntity.ok(result);
        } else {
            BaseResult result = new BaseResult(HttpStatus.BAD_REQUEST.value(), "Invalid Parameter");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }
    }
}

