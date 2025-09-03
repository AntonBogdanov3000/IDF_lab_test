package tests;

import com.IDFLab.api.ApiUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class BookCountTest extends BaseTest {

    @Test
    @DisplayName("Check lists titles of books for equal from api and ui")
    public void testCheckBookCount() {
        loginPage.clickBookStoreTab();
        Assertions.assertEquals(booksPage.getBookTitlesFromPage(), ApiUtils.getBooksTitles());
    }

}
