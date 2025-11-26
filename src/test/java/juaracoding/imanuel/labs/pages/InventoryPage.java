package juaracoding.imanuel.labs.pages;

import org.openqa.selenium.WebDriver;
import juaracoding.imanuel.labs.pages.components.HeaderComponent;

public class InventoryPage extends BasePage {

  private HeaderComponent headerComponent;

  public InventoryPage(WebDriver driver) {
    super(driver);
    headerComponent = new HeaderComponent(driver);
  }

  public HeaderComponent getHeaderComponent() {
    return headerComponent;
  }


}
