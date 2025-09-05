package com.serena.bookstore.persistence.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString
@NoArgsConstructor
public class Comment {
    private Integer id;
    private String content;
    private LocalDateTime commentDate;
    private Book book;
    private String username;
}
