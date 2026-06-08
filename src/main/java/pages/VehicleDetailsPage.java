package pages;

import com.microsoft.playwright.Page;

public class VehicleDetailsPage {

    private final Page page;

    public VehicleDetailsPage(Page page) {
        this.page = page;
    }

    public void enterVehicleDetails() {
        page.fill("#registration", "AB12CDE");
        page.click("#find-vehicle");
        page.click("#continue");
    }
}
