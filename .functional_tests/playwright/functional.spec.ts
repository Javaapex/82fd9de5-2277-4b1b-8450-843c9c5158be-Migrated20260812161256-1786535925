        import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://127.0.0.1:52660';

// Quick application health check (non-blocking — tests proceed even if unavailable)
test.beforeAll(async ({ request }) => {
  try {
    const resp = await request.get(baseUrl);
    if (resp.status() >= 500) {
      console.warn(`Warning: Application at ${baseUrl} returned status ${resp.status()}`);
    }
  } catch (e) {
    console.warn(`Warning: Application at ${baseUrl} is not reachable — tests will proceed`);
  }
});

test('Navigate to /index.jsp and verify page content renders correctly', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/index.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Page /index.jsp renders without errors', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/index.jsp`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await expect(page.locator('text=Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
test('Submit product form with valid data', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/products`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');  
  await page.screenshot({ path: 'screenshots/page-loaded.png', fullPage: true });
await page.locator('[name=name]').fill('Test Product');  
  await page.screenshot({ path: 'screenshots/fill-[name=name].png', fullPage: true });
await page.locator('[name=description]').fill('Test product description');  
  await page.screenshot({ path: 'screenshots/fill-[name=description].png', fullPage: true });
await page.locator('[name=price]').fill('10.99');  
  await page.screenshot({ path: 'screenshots/fill-[name=price].png', fullPage: true });
await page.locator('button[type=submit]').click();  
  await page.waitForTimeout(500);  
  await page.screenshot({ path: 'screenshots/click-button[type=submit].png', fullPage: true });
  await page.screenshot({ path: 'screenshots/result.png', fullPage: true });
});
