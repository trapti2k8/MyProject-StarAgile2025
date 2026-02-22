//import playwright library
import {test} from "@playwright/test"

test("This is the test for count hyperlink",async ({page}) => {
  

  // open the given URL
  await page.goto('https://tutorialsninja.com/demo/');

  ///Hyperlink count
        let allLinks=await page.locator("//a").all();
        console.log("Total Links are: "+allLinks.length);//73

        for(let ele of allLinks)
        {
            console.log(await ele.innerText());
           
            //console.log(text);
            if((await ele.innerText()).includes("MacBook"))
            {
                await ele.click();
                break;
            }
            
        }
        
        await page.waitForTimeout(2000);

})
