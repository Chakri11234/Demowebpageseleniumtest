package tests;

import org.testng.TestNG;
import java.util.Collections;

public class Runner {
    public static void main(String[] args) {
        TestNG testng = new TestNG();
        // Path to testng.xml relative to project root
        testng.setTestSuites(Collections.singletonList("testng.xml"));
        testng.run();
    }
}
