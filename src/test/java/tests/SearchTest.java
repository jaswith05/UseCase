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

        for (Object[] row : data) {

            String product = row[0].toString();

            sp.searchProduct(product);

            boolean result = sp.validateSearchResults(product);

            Assert.assertTrue(result,
                    "Search results do not match product: " + product);
        }
    }
}