package pages;

import com.microsoft.playwright.Page;

public class CoverSelectionPage {

    private final Page page;

    public CoverSelectionPage(Page page) {
        this.page = page;
    }

    public void selectCover() {
        page.click("#comprehensive-cover");
        page.click("#continue");
    }
}
