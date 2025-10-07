package com.sousaarthur.BookManager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sousaarthur.BookManager.dto.BookDTO;
import com.sousaarthur.BookManager.dto.ListBooksDTO;
import com.sousaarthur.BookManager.entity.Book;
import com.sousaarthur.BookManager.entity.Category;
import com.sousaarthur.BookManager.repository.BookRepository;
import com.sousaarthur.BookManager.repository.CategoryRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
public class BookController {

  @Autowired
  private BookRepository bookRepository;

  @Autowired
  private CategoryRepository categoryRepository;
  
  @PostMapping("/register")
  @Transactional
  public ResponseEntity<Book> register(@RequestBody @Valid BookDTO dto){

    Category category = categoryRepository.findById(dto.categoryId()).orElseThrow(() -> new RuntimeException("Categoria não encontrada!"));

    var book = new Book(dto, category);

    bookRepository.save(book);

    return ResponseEntity.ok(book);
  }

  @GetMapping
  public ResponseEntity<Page<ListBooksDTO>> listBooks(@PageableDefault(size = 10, sort = {"id"}) Pageable pagination){
    var page = bookRepository.findAll(pagination).map(ListBooksDTO::new);
    return ResponseEntity.ok(page);
  }

}
