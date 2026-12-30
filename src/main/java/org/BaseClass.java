package org;

import com.microsoft.playwright.*;

public class BaseClass {
    private static Playwright playwright;
    public static Page getPage() {
            playwright = Playwright.create();

            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));

            BrowserContext context = browser.newContext();

            Page page = context.newPage();

            return page;

    }
    public static void close(){
        if (playwright!=null){
            playwright.close();
        }
    }
}
