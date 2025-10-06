export interface TodoItem {
  id?: number;
  title: string;
  description: string;
  completed: boolean;
  createdAt?: string;
  updatedAt?: string;
  todoListId: number;
}

export interface TodoItemCreateRequest {
  title: string;
  description: string;
}
