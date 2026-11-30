package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class SideBarPage {
    private final SelenideElement login = $x("//div[contains(@class,'element-list' )]//a[@href='/login']");
    private final SelenideElement bookStore = $x("//div[contains(@class,'element-list' )]//a[@href='/books']");
    private final SelenideElement profile = $x("//div[contains(@class,'element-list' )]//a[@href='/profile']");

    public LoginPage goToLoginPage(){
        login.click();
        return new LoginPage();
    }
    public BookStorePage goToBookStorePage(){
        bookStore.click();
        return new BookStorePage();
    }
    public ProfilePage goToProfilePage(){
        profile.click();
        return new ProfilePage();
    }
}
