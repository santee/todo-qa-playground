import { Component, OnInit, inject, signal, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { TodoService } from '../../../services/todo.service';
import { TodoList } from '../../../models/todo-list.model';
import { TodoItem, TodoItemCreateRequest } from '../../../models/todo-item.model';

@Component({
  selector: 'app-todo-list-detail',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './todo-list-detail.component.html',
  styleUrls: ['./todo-list-detail.component.css'],
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class TodoListDetailComponent implements OnInit {
  private todoService = inject(TodoService);
  private route = inject(ActivatedRoute);
  private router = inject(Router);

  listId = signal<number | null>(null);
  todoList = signal<TodoList | null>(null);
  todoItems = signal<TodoItem[]>([]);

  newItemTitle = signal<string>('');
  newItemDescription = signal<string>('');

  error = signal<string | null>(null);

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      const id = params.get('id');
      if (id) {
        this.listId.set(+id);
        this.loadTodoList();
        this.loadTodoItems();
      }
    });
  }

  loadTodoList(): void {
    if (!this.listId()) return;

    this.error.set(null);

    this.todoService.getTodoListById(this.listId()!).subscribe({
      next: (list) => {
        this.todoList.set(list);
      },
      error: (err) => {
        console.error('Error loading todo list', err);
        this.error.set('Failed to load todo list. Please try again.');
      }
    });
  }

  loadTodoItems(): void {
    if (!this.listId()) return;

    this.error.set(null);

    this.todoService.getTodoItemsByListId(this.listId()!).subscribe({
      next: (items) => {
        this.todoItems.set(items);
      },
      error: (err) => {
        console.error('Error loading todo items', err);
        this.error.set('Failed to load todo items. Please try again.');
      }
    });
  }

  createTodoItem(): void {
    if (!this.listId() || !this.newItemTitle()) return;

    const request: TodoItemCreateRequest = {
      title: this.newItemTitle(),
      description: this.newItemDescription()
    };

    this.error.set(null);

    this.todoService.createTodoItem(this.listId()!, request).subscribe({
      next: (createdItem) => {
        this.todoItems.update(items => [...items, createdItem]);
        this.newItemTitle.set('');
        this.newItemDescription.set('');
      },
      error: (err) => {
        console.error('Error creating todo item', err);
        this.error.set('Failed to create todo item. Please try again.');
      }
    });
  }

  updateTodoItem(updatedItem: TodoItem): void {
    this.error.set(null);

    this.todoService.updateTodoItem(updatedItem.id!, updatedItem).subscribe({
      next: (item) => {
        this.todoItems.update(items =>
          items.map(i => i.id === item.id ? item : i)
        );
      },
      error: (err) => {
        console.error('Error updating todo item', err);
        this.error.set('Failed to update todo item. Please try again.');
      }
    });
  }

  toggleTodoItemCompletion(id: number): void {
    this.error.set(null);

    this.todoService.toggleTodoItemCompletion(id).subscribe({
      next: (item) => {
        this.todoItems.update(items =>
          items.map(i => i.id === item.id ? item : i)
        );
      },
      error: (err) => {
        console.error('Error toggling todo item completion status', err);
        this.error.set('Failed to update todo item status. Please try again.');
      }
    });
  }

  deleteTodoItem(id: number): void {
    this.error.set(null);

    this.todoService.deleteTodoItem(id).subscribe({
      next: () => {
        this.todoItems.update(items => items.filter(item => item.id !== id));
      },
      error: (err) => {
        console.error('Error deleting todo item', err);
        this.error.set('Failed to delete todo item. Please try again.');
      }
    });
  }

  goBack(): void {
    this.router.navigate(['/lists']);
  }
}
