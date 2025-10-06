import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'lists',
    pathMatch: 'full'
  },
  {
    path: 'lists',
    loadComponent: () => import('./components/todo-list/todo-lists/todo-lists.component').then(m => m.TodoListsComponent)
  },
  {
    path: 'lists/:id',
    loadComponent: () => import('./components/todo-list/todo-list-detail/todo-list-detail.component').then(m => m.TodoListDetailComponent)
  },
  {
    path: '**',
    redirectTo: 'lists'
  }
];
