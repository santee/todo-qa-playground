import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { TodoItem, TodoItemCreateRequest } from '../models/todo-item.model';
import { TodoList, TodoListCreateRequest } from '../models/todo-list.model';

@Injectable({
  providedIn: 'root'
})
export class TodoService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = '/api';

  // TodoList endpoints
  getAllTodoLists(): Observable<TodoList[]> {
    return this.http.get<TodoList[]>(`${this.apiUrl}/lists`);
  }

  getTodoListById(id: number): Observable<TodoList> {
    return this.http.get<TodoList>(`${this.apiUrl}/lists/${id}`);
  }

  createTodoList(request: TodoListCreateRequest): Observable<TodoList> {
    return this.http.post<TodoList>(`${this.apiUrl}/lists`, request);
  }

  updateTodoList(id: number, todoList: TodoList): Observable<TodoList> {
    return this.http.put<TodoList>(`${this.apiUrl}/lists/${id}`, todoList);
  }

  deleteTodoList(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/lists/${id}`);
  }

  // TodoItem endpoints
  getAllTodoItems(): Observable<TodoItem[]> {
    return this.http.get<TodoItem[]>(`${this.apiUrl}/items`);
  }

  getTodoItemsByListId(listId: number): Observable<TodoItem[]> {
    return this.http.get<TodoItem[]>(`${this.apiUrl}/lists/${listId}/items`);
  }

  getTodoItemById(id: number): Observable<TodoItem> {
    return this.http.get<TodoItem>(`${this.apiUrl}/items/${id}`);
  }

  createTodoItem(listId: number, request: TodoItemCreateRequest): Observable<TodoItem> {
    return this.http.post<TodoItem>(`${this.apiUrl}/lists/${listId}/items`, request);
  }

  updateTodoItem(id: number, todoItem: TodoItem): Observable<TodoItem> {
    return this.http.put<TodoItem>(`${this.apiUrl}/items/${id}`, todoItem);
  }

  toggleTodoItemCompletion(id: number): Observable<TodoItem> {
    return this.http.patch<TodoItem>(`${this.apiUrl}/items/${id}/toggle`, {});
  }

  deleteTodoItem(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/items/${id}`);
  }
}
