package Locators;

import com.microsoft.playwright.Page;
import org.BaseClass;

public class XPATH {
    public static void main(String[] args) {
        try {
            Page page = BaseClass.getPage();
            page.navigate("https://testautomationpractice.blogspot.com/");

            // 1. Absolute XPath - // /html/body/div[6]/div[1]
             page.locator("xpath=//div[1]/input[3]").fill("4367266458");

            // 2. Relative XPath - tagname[@attribute='value']
            page.locator("//input[@placeholder='Enter EMail']").fill("Ankit@gmail.com");

            // 3. Relative XPath without tagname - //*[@attribute='value']
            page.locator("//*[@placeholder='Enter Phone']").fill("8315676421");

            // 4. Multiple attributes - //tagname[@attribute1='value'][@attribute2='value']
            page.locator("//*[@class='form-control'][@id='textarea']").fill("Bengalore");

            // 5. AND operator
            page.locator("//*[@class='form-control' and @id='textarea']").fill("Bellandur, Bengalore");

            // 6. OR operator
            page.locator("//*[@placeholder='Enter Name' or @id='name']").fill("Ankit Agarwal");

            // 7. Inner text using text()
            System.out.println(page.locator("//*[text()='Automation Testing Practice']").textContent());

            // 8. Inner text using dot (.)
            System.out.println(page.locator("//*[.='Automation Testing Practice']").textContent());

            // 9. Contains attribute
            page.locator("//input[contains(@id,'datepick')]").fill("11/04/2004");

            // 10. Starts-with attribute
            page.locator("//input[starts-with(@id,'Wikipedia1_wikipedia')]").fill("search ankit");

            // 11. Chained XPath
            page.locator("//input[@placeholder='Enter EMail']/following-sibling::input").fill("8736476352");

            // 12. Normalize-space - Replace empty string with the required text
            page.locator("//*[normalize-space()='START']").click();

        } finally {
            BaseClass.close(); // runs even if a locator fails
        }
    }
}