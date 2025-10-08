package com.sousaarthur.BookManager.dto;

import java.time.LocalDateTime;
import com.sousaarthur.BookManager.entity.Book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookDTO(
  Long id,
  @NotBlank
  String title,
  @NotBlank
  String description,
  @NotBlank
  String author,
  @NotBlank
  String link,
  @NotNull
  String urlImage,
  LocalDateTime createdAt,
  Long categoryId,
  Boolean actived
) {
  public BookDTO(Book book){
    this(book.getId(), book.getTitle(), book.getDescription(), book.getAuthor(), book.getLink(), book.getUrlImage(), book.getCreatedAt(), book.getCategory().getId(), book.getActived());
  }
}