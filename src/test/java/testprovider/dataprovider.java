package testprovider;

import org.testng.annotations.DataProvider;

public class dataprovider {

    @DataProvider(name = "data")
    public static Object[][] data() {

        Object[][] objArr = new Object[5][2];

        objArr[0][0] = "TN";
        objArr[0][1] = "Karnataka";

        objArr[1][0] = "AP";
        objArr[1][1] = "Kerala";

        objArr[2][0] = "UP";
        objArr[2][1] = "Delhi";

        objArr[3][0] = "MH";
        objArr[3][1] = "Goa";

        objArr[4][0] = "KA";
        objArr[4][1] = "TN";

        return objArr;
    }
}