export interface TodoList {
  id?: number;
  name: string;
  createdAt?: string;
  itemCount?: number;
}

export interface TodoListCreateRequest {
  name: string;
}
