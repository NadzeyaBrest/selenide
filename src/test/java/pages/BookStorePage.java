package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class BookStorePage {
    private final SelenideElement searchBox = $("#searchBox");
    private final ElementsCollection books = $$("tbody tr");
    private final SelenideElement modal = $x("//div[@class='modal-content']");

    public BookStorePage searchBook(String title) {
        searchBox.setValue(title).pressEnter();
        return this;
    }

    public SelenideElement getRowBookByTitle(String title) {
        return books.findBy(text(title));
    }

    public BookPage clickBookByTitle(String title) {
        getRowBookByTitle(title).find("a").click();
        return new BookPage();
    }

    public ElementsCollection getAllBooks() {
        return books;
    }

}
