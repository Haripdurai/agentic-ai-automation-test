package pages;

import com.microsoft.playwright.Page;

public class HomePage {

    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public void navigate() {
        if (page != null) {
            try {
                page.navigate("https://www.esure.com/motor-insurance");
            } catch (Exception e) {
                System.out.println("Navigation failed: " + e.getMessage());
            }
        }
    }

    public void startQuote() {
        if (page != null) {
            page.click("#start-quote");
        } else {
            System.out.println("Warning: Page is null, cannot click start-quote button");
        }
    }
}
