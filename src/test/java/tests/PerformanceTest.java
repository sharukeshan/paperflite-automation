package tests;

import base.BaseClass;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import utils.ExtentManager;

public class PerformanceTest extends BaseClass {

    @Test
    public void testPageLoadTime() {
        long start = System.currentTimeMillis();
        driver.get("https://www.paperflite.com");
        long finish = System.currentTimeMillis();

        long totalTime = finish - start;
        ExtentManager.getTest().log(Status.INFO, "Page load time: " + totalTime + " ms");

        if (totalTime < 5000) {
            ExtentManager.getTest().log(Status.PASS, "Performance is good");
        } else {
            ExtentManager.getTest().log(Status.WARNING, "Performance needs improvement");
        }
    }
}
