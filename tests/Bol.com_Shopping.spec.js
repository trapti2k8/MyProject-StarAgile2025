
//import playwright library
import {test} from "@playwright/test"

test("This is test for Bol.com",async({page})=>{
//open Bol.com website
 await page.goto("https://www.bol.com/nl/nl/");
 console.log("This is is bol.com page");

 //search for watch in search box
 await page.locator("#searchfor").fill("watch");
 await page.keyboard.press("Enter");

 //Wait for result
 await page.waitForTimeout(2000);


//Click Smartwatches for women category
await page.locator("//*[@id='mainContent']/div[1]/div/div[2]/div[2]/ul/li[1]/a/button/span").click();










})
