package com.sousaarthur.BookManager.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

public record BookDTO(
  @NotBlank
  String title,
  @NotBlank
  String description,
  @NotBlank
  String author,
  @NotBlank
  String link,
  LocalDateTime createdAt,
  Long categoryId
) {}