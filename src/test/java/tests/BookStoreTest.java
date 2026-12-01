package tests;

import com.codeborne.selenide.ElementsCollection;
import core.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.BookPage;
import pages.BookStorePage;
import static com.codeborne.selenide.Selenide.open;


public class BookStoreTest extends BaseTest {
    @Test
    public void allBooksAreShowed() {
        open("/books");
        BookStorePage bookStorePage = new BookStorePage();
        ElementsCollection allBooks = bookStorePage.getAllBooks();
        Assertions.assertEquals(8, allBooks.size(), "Отображено неверное количество книг");
    }
    @Test
    public void addBook() {
        open("/books");
        BookStorePage bookStorePage = new BookStorePage();
        BookPage singleBook = bookStorePage.searchBook("Git Pocket Guide").clickBookByTitle("Git Pocket Guide");
        Assertions.assertEquals("Git Pocket Guide", singleBook.getTitle());
    }
}
