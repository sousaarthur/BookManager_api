package com.sousaarthur.BookManager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sousaarthur.BookManager.dto.CategoryDTO;
import com.sousaarthur.BookManager.repository.CategoryRepository;

@RestController
@RequestMapping("categories")
public class CategoriesController {
  
  @Autowired
  CategoryRepository repository;

  @GetMapping
  public ResponseEntity<Page<CategoryDTO>> listCategories(@PageableDefault(size = 30, sort = {"id"}) Pageable pagination){
    var page = repository.findAll(pagination).map(CategoryDTO::new);
    return ResponseEntity.ok(page);
  }

}
