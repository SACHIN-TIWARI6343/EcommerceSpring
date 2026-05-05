package com.example.Ecommerce.controller;



import com.example.Ecommerce.services.FakestoreCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("api/categories")

public class CategoryController {
    //@Autowired
    private final FakestoreCategoryService categoryService;

    public CategoryController(FakestoreCategoryService _categoryService)
    {
        this.categoryService = _categoryService;
    }

     @GetMapping
    public List<String> getCategory()
     {
         List<String> list = this.categoryService.getAllCatogories();
         return list;
     }
}
