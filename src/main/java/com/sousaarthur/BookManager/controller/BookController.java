package com.sousaarthur.BookManager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sousaarthur.BookManager.dto.BookDTO;
import com.sousaarthur.BookManager.dto.ListBooksDTO;
import com.sousaarthur.BookManager.dto.UpdateBookDTO;
import com.sousaarthur.BookManager.entity.Book;
import com.sousaarthur.BookManager.entity.Category;
import com.sousaarthur.BookManager.repository.BookRepository;
import com.sousaarthur.BookManager.repository.CategoryRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
@CrossOrigin(origins = "http://localhost:4200")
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
  @Transactional
  public ResponseEntity<Page<ListBooksDTO>> listBooks(@PageableDefault(size = 10, sort = {"id"}) Pageable pagination){
    var page = bookRepository.findByActivedTrue(pagination).map(ListBooksDTO::new);
    return ResponseEntity.ok(page);
  }

  @PutMapping("/update")
  @Transactional
  public ResponseEntity<BookDTO> updateBook(@RequestBody @Valid UpdateBookDTO dto){
    var book = bookRepository.getReferenceById(dto.id());
    Category category = null;
    if (dto.categoryId() != null) {
        category = categoryRepository.findById(dto.categoryId())
            .orElseThrow(() -> new RuntimeException("Categoria não encontrada!"));
    }
    book.updateBook(dto, category);
    bookRepository.save(book);
    return ResponseEntity.ok(new BookDTO(book));
  }

  @DeleteMapping("/delete/{id}")
  @Transactional
  public ResponseEntity<Book> deleteBook(@PathVariable Long id){
    var book = bookRepository.getReferenceById(id);
    book.excluir();
    bookRepository.save(book);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/view/{id}")
  @Transactional
  public ResponseEntity<ListBooksDTO> getBook(@PathVariable long id){
    var book = bookRepository.getReferenceById(id);
    return ResponseEntity.ok(new ListBooksDTO(book));
  }

}
