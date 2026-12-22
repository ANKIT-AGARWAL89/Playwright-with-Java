package Introduction;

import com.microsoft.playwright.*;

public class FirstPlaywrightCode {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

            BrowserContext context = browser.newContext();

            Page page = context.newPage();

            page.navigate("https://www.headout.com/");

            System.out.println(page.title());

            browser.close();
        }

    }
}
