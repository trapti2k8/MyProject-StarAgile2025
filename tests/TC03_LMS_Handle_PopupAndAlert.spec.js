
//Handle the cookies accept pop-up 


///import playwright library
import {test} from "@playwright/test"

test("This is test1",async({page})=>{
 
//open application
await page.goto("https://www.flixbus.nl");
console.log("This is is flixbus page");

//get the title and print itnetstat -aon | findstr :9323

let appTitle=await page.title();
console.log("Application title is: "+appTitle);

//Accept the cookie pop-up
 await page.getByText("Alles accepteren").click();

 
  await page .waitForTimeout(1000);
})


//Handle the alert message on Rediff.com

test.only("Alert handling through listener",async({page})=>{

    page.on("dialog",async(alertBox)=>{
        console.log("Alert text is: "+alertBox.message());
        console.log("Type of alert : "+alertBox.type());

        //ok
        await alertBox.accept();
        
     })


    await page.goto("https://mail.rediff.com/cgi-bin/login.cgi");

    //click on button
    await page.getByRole("button",{name:"Log In"}).click();
    //alert will open

    //enter email
    await page.locator("#login1").fill("test1234");

    await page.waitForTimeout(2000);
})