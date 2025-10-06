import { Component, OnInit, inject, signal, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { TodoService } from '../../../services/todo.service';
import { TodoList, TodoListCreateRequest } from '../../../models/todo-list.model';

@Component({
  selector: 'app-todo-lists',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './todo-lists.component.html',
  styleUrls: ['./todo-lists.component.css'],
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class TodoListsComponent implements OnInit {
  private todoService = inject(TodoService);

  todoLists = signal<TodoList[]>([]);
  newListName = signal<string>('');
  error = signal<string | null>(null);

  ngOnInit(): void {
    this.loadTodoLists();
  }

  loadTodoLists(): void {
    this.error.set(null);

    this.todoService.getAllTodoLists().subscribe({
      next: (lists) => {
        this.todoLists.set(lists);
      },
      error: (err) => {
        console.error('Error loading todo lists', err);
        this.error.set('Failed to load todo lists. Please try again.');
      }
    });
  }

  createTodoList(): void {
    if (!this.newListName()) return;

    const request: TodoListCreateRequest = {
      name: this.newListName()
    };

    this.error.set(null);

    this.todoService.createTodoList(request).subscribe({
      next: (createdList) => {
        this.todoLists.update(lists => [...lists, createdList]);
        this.newListName.set('');
      },
      error: (err) => {
        console.error('Error creating todo list', err);
        this.error.set('Failed to create todo list. Please try again.');
      }
    });
  }

  deleteTodoList(id: number): void {
    this.error.set(null);

    this.todoService.deleteTodoList(id).subscribe({
      next: () => {
        this.todoLists.update(lists => lists.filter(list => list.id !== id));
      },
      error: (err) => {
        console.error('Error deleting todo list', err);
        this.error.set('Failed to delete todo list. Please try again.');
      }
    });
  }
}
