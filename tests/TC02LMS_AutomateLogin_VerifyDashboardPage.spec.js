
//import palywright library


import {test,expect} from "@playwright/test"


test("This is test 2",async({page})=>{

    //Open OrangeHrm application
    await page.goto("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

    //Fill the login credentials as username and password
   await page.getByPlaceholder("Username").fill("Admin");
   await page.getByPlaceholder("Password").fill("admin123");

   //Click on login button
   await page.getByRole('button',{type:"submit"}).click();
 
   //Assertion for homePage Url by elemnet present on dashbaord
   let appUrl=page.url(); 
       console.log("Application url: "+appUrl);
       expect(appUrl).toEqual("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
       expect(appUrl).toContain("dashboard");
  await page.waitForTimeout(2000);
    
})