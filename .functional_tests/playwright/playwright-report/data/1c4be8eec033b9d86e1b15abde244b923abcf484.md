# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> Verify / renders with title Sorim Technologies - Attendance Report and expected content >> page content renders with expected elements
- Location: functional.spec.ts:17:7

# Error details

```
Error: expect(locator).toBeVisible() failed

Locator: locator('text=Sorim Technologies - Attendance Report')
Expected: visible
Timeout: 5000ms
Error: element(s) not found

Call log:
  - Expect "toBeVisible" with timeout 5000ms
  - waiting for locator('text=Sorim Technologies - Attendance Report')

```

```yaml
- img "Sorim Technologies logo"
- text: Attendance Report Log Wednesday 6/17/2026 03:49:43 PM Select date and type, then click the Send button to submit your report. Date
- textbox "Date": 2026-06-17
- text: Type
- combobox "Type":
  - option "Daily" [selected]
  - option "Weekly"
- button "Send"
- text: Recent Logs
- table:
  - rowgroup:
    - row "Date Type Summary Status":
      - columnheader "Date"
      - columnheader "Type"
      - columnheader "Summary"
      - columnheader "Status"
  - rowgroup
- button "1"
- text: Powered by Sorim Technologies Pvt Ltd
```

# Test source

```ts
  1  | import { test, expect } from '@playwright/test';
  2  | import { emptyHistory, singleHistoryRow, multiPageHistory } from './mocks/historyData.js';
  3  | 
  4  | const baseUrl = process.env.BASE_URL || 'http://localhost:51044';
  5  | 
  6  | test.describe('Verify / renders with title Sorim Technologies - Attendance Report and expected content', () => {
  7  |   test.beforeEach(async ({ page }) => {
  8  |   await page.route('/api/attendance/history', async (route) => {
  9  |   await route.fulfill({ status: 200, contentType: 'application/json', body: JSON.stringify(emptyHistory) });
  10 | });
  11 | await page.route('/api/attendance/**', async (route) => {
  12 |   await route.fulfill({ status: 200, contentType: 'application/json', body: JSON.stringify({ message: 'Mocked' }) });
  13 | });
  14 |     await page.goto(`${baseUrl}/`);
  15 |   });
  16 | 
  17 |   test('page content renders with expected elements', async ({ page }) => {
> 18 |   await expect(page.locator('text=Sorim Technologies - Attendance Report')).toBeVisible();
     |                                                                             ^ Error: expect(locator).toBeVisible() failed
  19 | await expect(page.locator('text=Loading...')).toBeVisible();
  20 | await expect(page.locator('text=Are you sure you want to send report?')).toBeVisible();
  21 | await expect(page.locator('#sendBtn')).toBeVisible();
  22 | await expect(page.locator('#date')).toBeVisible();
  23 | await expect(page.locator('#type')).toBeVisible();
  24 | const today = new Date().toISOString().split('T')[0];  
  25 |   await expect(page.locator('#date')).toHaveValue(today);
  26 | await expect(page.locator('#type')).toHaveValue('daily');
  27 | await page.locator('#type').selectOption('weekly');
  28 | await expect(page.locator('#type')).toHaveValue('weekly');
  29 | await page.locator('#type').selectOption('daily');
  30 | await expect(page.locator('#type')).toHaveValue('daily');
  31 | await expect(page.locator('table')).toBeVisible();
  32 | await expect(page.locator('text=Date')).toBeVisible();
  33 | await expect(page.locator('text=Type')).toBeVisible();
  34 | await expect(page.locator('text=Summary')).toBeVisible();
  35 | await expect(page.locator('text=Status')).toBeVisible();
  36 | await expect(page.locator('#pagination')).toBeVisible();
  37 | await page.locator('#date').fill('');
  38 | await page.locator('#sendBtn').click();
  39 | page.on('dialog', async (dialog) => {  
  40 |     expect(dialog.message()).toBeTruthy();  
  41 |     await dialog.dismiss();  
  42 |   });
  43 | await page.locator('#date').fill('2026-06-17');
  44 | await page.locator('#sendBtn').click();
  45 | await expect(page.locator('#confirmModal')).toBeVisible({ timeout: 5000 });
  46 | await page.locator('#closeModal').click();
  47 | await expect(page.locator('#confirmModal')).not.toBeVisible({ timeout: 5000 });
  48 | await page.locator('#sendBtn').click();
  49 | await expect(page.locator('#confirmModal')).toBeVisible({ timeout: 5000 });
  50 | await page.locator('#confirmSend').click();
  51 | await expect(page.locator('#loadingModal')).toBeVisible({ timeout: 5000 });
  52 | await expect(page.locator('#loadingModal')).not.toBeVisible({ timeout: 5000 });
  53 | await expect(page.locator('#successModal')).toBeVisible({ timeout: 5000 });
  54 | await page.locator('#closeSuccess').click();
  55 | await expect(page.locator('#successModal')).not.toBeVisible({ timeout: 5000 });
  56 |   });
  57 | });
  58 | 
```