import { Component, Input, Output, EventEmitter, ChangeDetectionStrategy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TodoItem } from '../../models/todo-item.model';

@Component({
  selector: 'app-todo-item',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './todo-item.component.html',
  styleUrls: ['./todo-item.component.css'],
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class TodoItemComponent {
  @Input() item!: TodoItem;

  @Output() toggleCompletion = new EventEmitter<number>();
  @Output() deleteItem = new EventEmitter<number>();
  @Output() updateItem = new EventEmitter<TodoItem>();

  onToggleCompletion(): void {
    this.toggleCompletion.emit(this.item.id);
  }

  onDeleteItem(): void {
    this.deleteItem.emit(this.item.id);
  }
}
