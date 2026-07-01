package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            String reportDir = ConfigReader.getReportDir();
            new java.io.File(reportDir).mkdirs();
            ExtentSparkReporter spark = new ExtentSparkReporter(reportDir + "/AirbnbTestReport.html");
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("Airbnb UI Test Report");
            spark.config().setReportName("Airbnb Selenium Automation Results");
            spark.config().setTimeStampFormat("dd MMM yyyy HH:mm:ss");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("App", "Airbnb");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Environment", "Production");
            extent.setSystemInfo("Framework", "Selenium + TestNG + Maven + Jenkins");
        }
        return extent;
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}
