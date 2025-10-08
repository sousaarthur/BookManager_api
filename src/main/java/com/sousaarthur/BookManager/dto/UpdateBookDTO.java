package com.sousaarthur.BookManager.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.NotNull;

public record UpdateBookDTO(
  @NotNull
  Long id,
  String title,
  String description,
  String author,
  String link,
  String urlImage,
  LocalDateTime createdAt,
  Long categoryId,
  Boolean actived
) {}
