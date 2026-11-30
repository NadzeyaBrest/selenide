package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ProfilePage {
    private final SelenideElement goToBookStoreButton = $("#gotoStore");
    private final SelenideElement deleteAccountButton = $(byText("Delete Account"));
    private final SelenideElement deleteAllBooksButton = $(byText("Delete All Books"));
    private final SelenideElement logOutButton = $(byText("Logout"));
    private final SelenideElement searchBox = $("#searchBox");
    private final SelenideElement userName = $("#userName-value");
    private final SelenideElement bookTables = $("table");
    private final ElementsCollection collectionOfBooks = $$("tbody tr");

    public BookStorePage clickGoToBookStoreButton() {
        goToBookStoreButton.click();
        return new BookStorePage();
    }

    public ProfilePage deleteAllBooksButton() {
        deleteAllBooksButton.click();
        return this;
    }

    public SelenideElement getRowByTitle(String title) {
        return $("tbody tr").shouldHave(text(title));
    }

    public void searchBooks(String title) {
        searchBox.setValue(title);
    }

    public ProfilePage clickDeleteButtonAndConfirm(String title) {
        getRowByTitle(title).find("div.action-buttons").click();
        $x("//div[@class='modal-content']").shouldBe(visible).find(byText("Ok")).click();
        return this;
    }

    public ProfilePage clickDeleteButtonAndDidNotConfirm(String title) {
        getRowByTitle(title).find("div.action-buttons").click();
        $x("//div[@class='modal-content']").shouldBe(visible).find(byText("Cancel")).click();
        return this;
    }


}
