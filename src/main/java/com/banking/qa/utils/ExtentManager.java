package com.banking.qa.utils;

import java.io.File;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() 
    {
        if (extent == null) {
            new File(System.getProperty("user.dir") + "/reports").mkdirs();
            String reportPath = System.getProperty("user.dir") + "/reports/AutomationReport.html";

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle("Banking Hybrid Automation Report");
            sparkReporter.config().setReportName("ParaBank UI & API Test Execution");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Application", "ParaBank Online Banking");
            extent.setSystemInfo("Framework", "Selenium + Rest Assured + TestNG");
            extent.setSystemInfo("Tester", "QA Automation Engineer");
        }
        return extent;
    }
}