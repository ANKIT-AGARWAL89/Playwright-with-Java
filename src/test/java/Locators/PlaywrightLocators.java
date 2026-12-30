package Locators;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.BaseClass;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PlaywrightLocators {
    public static void main(String[] args) {
        try {
            Page page = BaseClass.getPage();
            page.navigate("https://testautomationpractice.blogspot.com/");

            // getByRole() - for buttons, links
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("START")).click();
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("name")).fill("Ankit");

            // getByText() - find visible text, then click or read it (not for typing into inputs)
            System.out.println(page.getByText("Email:").textContent());
            System.out.println(page.getByText("Email", new Page.GetByTextOptions().setExact(false)).textContent());
            assertThat(page.getByText(Pattern.compile("welcome, john$", Pattern.CASE_INSENSITIVE))).isVisible();


            // getByPlaceholder() - <input placeholder="Enter your email">
            page.getByPlaceholder("Enter EMail").fill("ankit@example.com");
            page.getByPlaceholder("Enter Phone").fill("9022342245");

            // getByLabel() - needs the label's "for" to match the input's "id"
            // <label for="textarea">Address:</label> <textarea id="textarea">
            page.getByLabel("Address:").fill("Bangalore");

            // getByAltText() - <img alt="playwright logo" src="/img/playwright-logo.svg" width="100" />
            // page.getByAltText("playwright logo").click();

            // getByTitle() - <span title='Issues count'>25 issues</span>
            // assertThat(page.getByTitle("Issues count")).hasText("25 issues");

            // getByTestId() - By default => data-testid attribute, can configure it by calling Selectors.setTestIdAttribute().
            // page.getByTestId("directions").click(); <button data-testid="directions">Itinéraire</button>
            // playwright.selectors().setTestIdAttribute("data-pw");
            // page.getByTestId("directions").click();  <button data-pw="directions">Itinéraire</button>

        } finally {
            BaseClass.close(); // runs even if a locator fails
        }
    }
}
