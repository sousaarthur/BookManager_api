package com.sousaarthur.BookManager.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.sousaarthur.BookManager.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
 Page<Book> findByActivedTrue(Pageable pageable);
}
