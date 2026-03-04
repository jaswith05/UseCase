package tests;

import base.BaseTest;
import pages.SearchPage;
import utils.CSVReader;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test
    public void searchMultipleProductsTest() {

        SearchPage sp = new SearchPage();

        sp.openProductsPage();

        Object[][] data = CSVReader.getCSVDataAsObject(
                "src/test/resources/products.csv");

        // first product
        String product1 = data[0][0].toString();

        sp.searchProduct(product1);

        boolean result1 = sp.validateSearchResults(product1);

        Assert.assertTrue(result1,
                "Search results do not match product: " + product1);


        // second product
        String product2 = data[1][0].toString();

        sp.searchProduct(product2);

        boolean result2 = sp.validateSearchResults(product2);

        Assert.assertTrue(result2,
                "Search results do not match product: " + product2);
    }
}