import config.BrowserFactory;
import config.BrowserType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import pages.AuthPage;
import pages.MainPage;
import pages.RegisterPage;

public abstract class BaseTest {

    protected final RegisterPage registerPage = new RegisterPage();
    protected final AuthPage authPage = new AuthPage();
    protected final MainPage mainPage = new MainPage();

    protected BrowserType currentBrowser;

    @BeforeEach
    public void setUp() {
    }

    @AfterEach
    public void tearDown() {
        BrowserFactory.closeBrowser();
    }
}
