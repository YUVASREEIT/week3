package testprovider;

import org.testng.annotations.Test;

public class TestClass {

    @Test(dataProvider = "data", dataProviderClass = DataProviderExample.class)
    public void bookingTest(String source, String destination) {

        System.out.println("From: " + source + " To: " + destination);
    }
}