package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenPageTest extends BaseTest {

        @Test
        public void openTest() {
            String title = driver.getTitle();
            Assert.assertTrue(title.contains("Google"));
            System.out.println("Hello");//перевіряє, що сторінка успішно відкрилась через перевірку title
        }
    }
