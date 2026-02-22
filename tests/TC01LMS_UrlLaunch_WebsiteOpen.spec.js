
 //import playwright library
  import {test,expect, chromium} from "@playwright/test";

 //browser-->context--->page--->app
  test("Test for browser fixture",async({browser})=>{

 //Creates a new browser context. It won't share cookies/cache with other browser contexts.  
 //from current browser open context
    let context1=await browser.newContext();

 //Creates a new page in the browser context.
 //from newcontxt open new page(tab1)
    let page1=await context1.newPage();

  //open application
   await page1.goto("https://www.google.com");

 //get the title and print itnetstat -aon | findstr :9323
  let appTitle=await page1.title();
  console.log("Application title is: "+appTitle);

  await page1.waitForTimeout(2000);

})