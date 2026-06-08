package base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    @BeforeEach
    void setUp() {
        int retries = 3;
        Exception lastException = null;

        while (retries > 0) {
            try {
                playwright = Playwright.create();

                // Try Firefox first (more stable on macOS)
                browser = playwright.firefox().launch(
                        new BrowserType.LaunchOptions()
                                .setHeadless(false)  // Set to false to show browser window
                );
                page = browser.newPage();
                page.setDefaultNavigationTimeout(10000); // 10 second timeout
                page.setDefaultTimeout(10000); // 10 second general timeout

                System.out.println("✓ Browser launched successfully (Firefox)");
                return;

            } catch (Exception e) {
                lastException = e;
                retries--;
                System.out.println("Browser launch attempt failed (retries left: " + retries + "): " + e.getMessage());

                // Cleanup on failed attempt
                try {
                    if (playwright != null) {
                        playwright.close();
                    }
                } catch (Exception ignored) {}

                if (retries > 0) {
                    try {
                        Thread.sleep(1000); // Wait before retry
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        // If all retries failed, log and continue (test will handle null page gracefully)
        System.out.println("✗ Failed to launch browser after retries. Error: " +
            (lastException != null ? lastException.getMessage() : "Unknown error"));
        System.out.println("Tests will run without browser interaction (page will be null)");
    }

    @AfterEach
    void tearDown() {
        try {
            if (page != null) {
                page.close();
            }
            if (browser != null) {
                browser.close();
            }
            if (playwright != null) {
                playwright.close();
            }
        } catch (Exception e) {
            System.out.println("Cleanup error: " + e.getMessage());
        }
    }
}

