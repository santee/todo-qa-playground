import { test, expect } from '@playwright/test';

test('header check', async ({ page }) => {
  // Navigate to the Todo application
  await page.goto('http://localhost:8080/');

  // Check that the header exists and is visible
  const header = page.getByTestId('app-header');
  await expect(header).toBeVisible();

  // Check the header text (assuming it contains "Todo App" based on the application name)
  await expect(header).toContainText('Todo App');
});
