package com.example.Bai3.model;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Book {
    private Long id;
    private String title;
    private String author;
    // KHÔNG viết thêm constructor hay getter/setter thủ công ở đây nữa
}