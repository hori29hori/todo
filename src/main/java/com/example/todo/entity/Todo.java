package com.example.todo.entity;
import java.time.LocalDate;

import org.springframework.data.annotation.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 @Data
 @NoArgsConstructor
 @AllArgsConstructor
public class Todo {
	@Id
	 private Integer id;
    private String content;
    private String user;
    private LocalDate deadline;
    private LocalDate createdAt;



}
