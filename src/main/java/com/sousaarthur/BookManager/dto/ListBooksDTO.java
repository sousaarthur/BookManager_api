package com.sousaarthur.BookManager.dto;

import java.time.LocalDateTime;
import com.sousaarthur.BookManager.entity.Book;
import com.sousaarthur.BookManager.entity.Category;

public record ListBooksDTO(
  Long id,
  String title,
  String description,
  String author,
  String link,
  String urlImage,
  LocalDateTime createdAt,
  Category category,
  Boolean actived
) {
  
  public ListBooksDTO(Book book){
    this(
      book.getId(),
      book.getTitle(),
      book.getDescription(),
      book.getAuthor(),
      book.getLink(),
      book.getUrlImage(),
      book.getCreatedAt(),
      book.getCategory(),
      book.getActived()
    );
  }
}
