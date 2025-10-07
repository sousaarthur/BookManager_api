package com.sousaarthur.BookManager.dto;

import java.time.LocalDateTime;
import com.sousaarthur.BookManager.entity.Book;
import com.sousaarthur.BookManager.entity.Category;

public record ListBooksDTO(
  String title,
  String description,
  String author,
  String link,
  LocalDateTime createdAt,
  Category category
) {
  
  public ListBooksDTO(Book book){
    this(
      book.getTitle(),
      book.getDescription(),
      book.getAuthor(),
      book.getLink(),
      book.getCreatedAt(),
      book.getCategory()
    );
  }
}
