package com.sousaarthur.BookManager.entity;

import java.time.LocalDateTime;

import com.sousaarthur.BookManager.dto.BookDTO;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "books")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Book {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String title;
  private String description;
  private String author;
  private String link;

  @ManyToOne
  @JoinColumn(name = "category_id", nullable = false)
  private Category category;

  @Column(name = "created_at", updatable = false)
  private LocalDateTime createdAt;

  @PrePersist
  protected void onCreate() {
    this.createdAt = LocalDateTime.now();
  }

  public Book(BookDTO book, Category category) {
    this.title = book.title();
    this.description = book.description();
    this.author = book.author();
    this.link = book.link();
    this.createdAt = book.createdAt();
    this.category = category;
  }
}

