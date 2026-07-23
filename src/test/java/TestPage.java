import org.example.ContactUsForm;
import org.example.ProductsPage;
import org.example.TestCasesPage;
import org.testng.annotations.Test;

public class TestPage extends BaseTest{

    @Test
    public void testCase6 () {
        driver.get("https://www.automationexercise.com/");
        ContactUsForm page = new ContactUsForm(driver);
        page.homePageVisible();
        page.clickContactUs();
        page.homeInTouchVisible();
        page.allFields();
        page.submit();
       page.contactUsAlert();
        page.verifySuccessMessage();
        page.clickingHomeBut();
        page.homePageVisible();
    }

    @Test
    public void testCase7 () {
        driver.get("https://automationexercise.com/");
        TestCasesPage page = new TestCasesPage(driver);
        page.homePageVisible();
        page.clickTestCases();
        page.navigation();
    }

    @Test
    public void testCase8 () {
        driver.get("https://automationexercise.com/");
        ProductsPage page = new ProductsPage(driver);
        page.homePageVisible();
        page.clickProducts();
        page.productPageNavigation();
        page.productListVisible();
        page.clickViewProduct();

    }
    @Test
    public void testCase9 () {
        driver.get("https://automationexercise.com/");
        ProductsPage page = new ProductsPage(driver);
        page.clickProducts();
        page.verifyProductsRelatedToSearch("Blue");
        page.verifySearchedProductsVisible();

    }
@Test
    public void testCase10 () {
        driver.get("https://automationexercise.com/");
        ProductsPage page = new ProductsPage(driver);
        page.scrollToFooter();
        page.verifySuccessMessage();

}

}
