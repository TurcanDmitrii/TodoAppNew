package com.turcandmitrii.todo_app_new.repositories;


import com.turcandmitrii.todo_app_new.model.TodoItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoItemRepository extends JpaRepository<TodoItem, Long> {

}
