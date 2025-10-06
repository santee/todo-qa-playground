import { Component, ChangeDetectionStrategy } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet],
  template: `
    <div class="app-container">
      <header>
        <h1 [attr.data-testid]="'app-header'">{{title}}</h1>
      </header>
      <main>
        <router-outlet />
      </main>
      <footer>
        &copy; 2025 Todo App
      </footer>
    </div>
  `,
  styleUrl: './app.css',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class App {
  title = 'Todo App';
}
