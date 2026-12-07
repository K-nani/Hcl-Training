package org.project.service;

import org.junit.jupiter.api.Test;
import org.testng.TestNG;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RunNgSuiteTest {

    @Test
    public void executeTestNG() {

        TestNG testng = new TestNG();

        testng.setTestSuites(
                Collections.singletonList("D:\\Hcl Training\\mavenproject\\testing.xml")
        );

        testng.run();

        assertEquals(
                0,
                testng.getStatus(),
                "TestNG execution failed"
        );
    }
}
