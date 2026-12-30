package Locators;

import com.microsoft.playwright.Page;
import org.BaseClass;

public class CSS {
    public static void main(String[] args) {
        try {
            Page page = BaseClass.getPage();
            page.navigate("https://testautomationpractice.blogspot.com/");

            // ID only - #ID
            page.locator("css=#name").fill("Ankit Agarwal");

            // Tag + ID - TAG#ID
            page.locator("css=input#email").fill("Ankit@gmail.com");

            // Tag + Class - TAG.CLASSNAME
            // page.locator("input.search-box-text").fill("3");

            // Class only - .CLASSNAME
           // page.locator(".search-box-text").fill("4");

            // Tag + Attribute - TAG[ATTRIBUTENAME = 'ATTRIBUTEVALUE']
            page.locator("input[placeholder='Enter Phone']").fill("8934863822");

            // 6. Tag + Class + Attribute - TAG.CLASSNAME[ATTRIBUTENAME = 'ATTRIBUTEVALUE']
            page.locator("textarea.form-control[id='textarea']").fill("Bengalore");

        } finally {
            BaseClass.close(); // runs even if a locator fails
        }
    }
}