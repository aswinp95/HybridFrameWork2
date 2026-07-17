package tests;

import org.testng.annotations.Test;
import base.BaseTest;

public class SanityTest extends BaseTest {

    @Test
    public void checkDriverIsNotNull() {
        System.out.println("Inside test - driver is: " + getDriver());
    }
}