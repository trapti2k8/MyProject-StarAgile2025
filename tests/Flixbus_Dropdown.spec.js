import { test, expect } from "@playwright/test";

test("FlixBus departure date selection", async ({ page }) => {
  // Open FlixBus
  await page.goto("https://www.flixbus.nl");

  // Accept cookies
  await page.getByText("Alles accepteren").click();
 
  //Wait for page to be load 
  await page.waitForTimeout(1500);
  
  //Click on return radio button
  await page.getByLabel("Retour").check({ force: true });

  // Fill From/To
  await page.locator("#searchInput-from").fill("Rotterdam");
  await page.locator("#searchInput-to").fill("London");

  //Click on departure and destination date
  
  await page.evaluate(() => {
  let from = document.querySelector('#dateInput-from') //as HTMLInputElement;
  let to = document.querySelector('#dateInput-to') //as HTMLInputElement;

  from.value = '2026-01-14';
  to.value = '2026-02-26';

  from.dispatchEvent(new Event('input', { bubbles: true }));
  to.dispatchEvent(new Event('input', { bubbles: true }));
});

// Open passenger dropdown
//await page.locator("#productSummary").click();

 //Wait for page to be load 
 // await page.waitForTimeout(1000);

 //let adultsButton = await page.locator('').click();



 })
  
