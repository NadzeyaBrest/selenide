package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Alert;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.switchTo;

public class BookPage {
    private final SelenideElement backToBookStorePage = $(byText("Back To Book Store"));
    private final SelenideElement addToYourCollectionPageButton = $(byText("Add To Your Collection"));
    public BookStorePage backToBookStore() {
        backToBookStorePage.click();
        return new BookStorePage();
    }
    public BookPage successAddedToYourCollection(){
        addToYourCollectionPageButton.click();
       switchTo().alert().accept();
        return this;
    }
    public String checkAlertTextAfterAddingBook (){
        addToYourCollectionPageButton.click();
        Alert alert = switchTo().alert();
        return alert.getText();
    }



}
