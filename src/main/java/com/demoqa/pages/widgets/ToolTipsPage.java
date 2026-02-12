package com.demoqa.pages.widgets;

import com.demoqa.core.BasePage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ToolTipsPage extends BasePage {

    public ToolTipsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "toolTipButton")
    WebElement toolTipButton;

    // ⚠️ Динамический tooltip лучше через By
    By tooltipLocator = By.id("buttonToolTip");

    public ToolTipsPage hoverMouseOnToolTips() {
        scrollWithJS(0, 200);
        actions.moveToElement(toolTipButton)
                .pause(java.time.Duration.ofMillis(500)) // даем JS время показать tooltip
                .perform();
        return this;
    }

    public ToolTipsPage verifyToolTips(String expectedText) {
        // ⚠️ ждем элемент через By, а не через WebElement
        WebElement tooltip = getWait(5)
                .until(driver -> driver.findElement(tooltipLocator));
        Assertions.assertEquals(expectedText, tooltip.getText());
        return this;
    }
}
