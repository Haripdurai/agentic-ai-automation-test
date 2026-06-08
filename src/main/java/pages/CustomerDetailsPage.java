package pages;

import com.microsoft.playwright.Page;

public class CustomerDetailsPage {

    private final Page page;

    public CustomerDetailsPage(Page page) {
        this.page = page;
    }

    public void enterCustomerDetails() {
        page.fill("#firstName", "Hari");
        page.fill("#lastName", "Durai");
        page.fill("#dob", "01/01/1985");
        page.fill("#email", "hari.test@email.com");
        page.click("#continue");
    }
}
