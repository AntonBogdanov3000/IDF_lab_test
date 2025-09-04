package tests;

import com.idflab.api.ApiUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.*;

public class BookCountTest extends BaseTest {

    private final static Logger logger = LogManager.getLogger();

    @BeforeEach
    public void setUp(TestInfo testInfo) {
        logger.info("Test method running : {}", testInfo.getDisplayName());
    }

    @Test
    @DisplayName("Check lists titles of books for equal from api and ui")
    public void testCheckBookCount() {
        loginPage.clickBookStoreTab();
        Assertions.assertEquals(booksPage.getBookTitlesFromPage(), ApiUtils.apiGetBooksTitles());
    }

}
