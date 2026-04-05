package com.example.todo.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.example.todo.entity.Todo;

@Repository
public class TodoRepository {

    private final JdbcTemplate jdbc;

    public TodoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // 一覧取得
    public List<Todo> findAll() {
        String sql = "SELECT * FROM todo ORDER BY id";

        return jdbc.query(sql, new RowMapper<Todo>() {
            @Override
            public Todo mapRow(ResultSet rs, int rowNum) throws SQLException {
                Todo todo = new Todo();
                todo.setId(rs.getInt("id"));
                todo.setContent(rs.getString("content"));
                todo.setUser(rs.getString("user"));
                todo.setDeadline(rs.getDate("deadline").toLocalDate());
                todo.setCreatedAt(rs.getDate("createdAt").toLocalDate());
                return todo;
            }
        });
    }

    // タスク追加
    public void insert(Todo todo) {
    	String sql = "INSERT INTO todo (content, \"user\", deadline, createdAt) VALUES (?, ?, ?, ?)";

        jdbc.update(
            sql,
            todo.getContent(),
            todo.getUser(),
            todo.getDeadline(),
            todo.getCreatedAt()
        );
    }
    public List<Todo> findToday() {
        String sql = "SELECT * FROM todo WHERE deadline = CURRENT_DATE";

        return jdbc.query(sql, (rs, rowNum) -> new Todo(
            rs.getInt("id"),
            rs.getString("content"),
            rs.getString("user"),
            rs.getDate("deadline").toLocalDate(),
            rs.getDate("createdAt").toLocalDate()
        ));
    }

    public List<Todo> findSorted() {
        String sql = "SELECT * FROM todo ORDER BY deadline ASC";

        return jdbc.query(sql, (rs, rowNum) -> new Todo(
            rs.getInt("id"),
            rs.getString("content"),
            rs.getString("user"),
            rs.getDate("deadline").toLocalDate(),
            rs.getDate("createdAt").toLocalDate()
        ));
    }


}