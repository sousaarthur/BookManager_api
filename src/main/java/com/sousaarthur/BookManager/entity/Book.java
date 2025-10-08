package com.sousaarthur.BookManager.entity;

import java.time.LocalDateTime;

import com.sousaarthur.BookManager.dto.BookDTO;
import com.sousaarthur.BookManager.dto.UpdateBookDTO;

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
  private String urlImage;
  private Boolean actived;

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
    this.urlImage = book.urlImage();
    this.createdAt = book.createdAt();
    this.category = category;
    this.actived = true;
  }

  public void updateBook(UpdateBookDTO dto, Category category){
    if(dto.title() != null){
      this.title = dto.title();
    }
    if(dto.description() != null){
      this.description = dto.description();
    }
    if(dto.author() != null){
      this.author = dto.author();
    }
    if(dto.link() != null){
      this.link = dto.link();
    }
    if(dto.categoryId() != null){
      this.category = category;
    }
    if(dto.actived() != null){
      this.actived = dto.actived();
    }
  }

  public void excluir(){
    this.actived = false;
  }
}

