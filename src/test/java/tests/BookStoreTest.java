package tests;

import com.codeborne.selenide.ElementsCollection;
import core.BaseTest;
import pages.BookPage;
import pages.BookStorePage;


public class BookStoreTest extends BaseTest {

public void addNewBook(){
    BookStorePage bookStorePage = new BookStorePage();
    BookPage bookPage = bookStorePage.searchBook("Git Pocket Guide").clickBookByTitle("Git Pocket Guide");
    ElementsCollection currentBooks = bookStorePage.getAllBooks();
}
}
