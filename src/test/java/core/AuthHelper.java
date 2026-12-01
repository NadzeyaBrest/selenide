package core;

import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.Cookie;
import pages.LoginPage;
import pages.RegisterPage;

import java.util.Set;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class AuthHelper {
    private static String cashedUser;
    private static String cashedPassword;
    private static Set<Cookie> cashedCookies;

    public static void createUserAndCacheSession() {
        if (cashedCookies != null) return;
        open("/login");
        LoginPage loginPage = new LoginPage();
        RegisterPage registerPage = loginPage.pressNewUser();

        registerPage.enterFirstName()
                .enterLastName()
                .enterUserName()
                .enterPassword()
                .clickButtonRegister()
                .getAlertTextAndAccept();
        cashedUser = registerPage.getGeneratedUserName();
        cashedPassword = registerPage.getGeneratedPassword();
        registerPage.clickBackLogin()
                .enterUserName(cashedUser)
                .enterPassword(cashedPassword)
                .pressLoginButton();
        $(byText("Logout")).shouldBe(visible);
        cashedCookies = WebDriverRunner.getWebDriver().manage().getCookies();
    }

    public static void loginWithCashedCookies() {
        AuthHelper.createUserAndCacheSession();
        open("/books");
        for (Cookie cookie : cashedCookies) {
            System.out.println("cookie" + cookie);
            WebDriverRunner.getWebDriver().manage().addCookie(cookie);

        }
        refresh();

    }

    public static String getCashedUsed() {
        return cashedUser;
    }

    public static String getCashedPassword() {
        return cashedPassword;
    }
}
