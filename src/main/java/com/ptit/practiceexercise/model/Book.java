package com.ptit.practiceexercise.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Book {
    private String isbn;
    private String title;
    private String author;
    private String genre;
    private Integer stock; // Đổi sang Integer để dễ validate null/âm
}