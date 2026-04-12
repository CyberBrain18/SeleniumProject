//package com.example;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;

//public class App {

  //  public static void main(String[] args) {
//
  //      System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
//
   //     ChromeOptions options = new ChromeOptions();
  //      options.setExperimentalOption("debuggerAddress", "127.0.0.1:9222");
//
  //      WebDriver driver = new ChromeDriver(options);
//
  //      try {

            // Open website
    //        driver.get("https://www.saucedemo.com/");

            // Login
      //      driver.findElement(By.id("user-name")).sendKeys("standard_user");
        //    driver.findElement(By.id("password")).sendKeys("secret_sauce");
          //  driver.findElement(By.id("login-button")).click();

//            Thread.sleep(3000);
//
//            System.out.println("Login Successful");

            // Add product to cart
//            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

  //          System.out.println("Product Added to Cart");

//            Thread.sleep(2000);

            // Open cart
  //          driver.findElement(By.className("shopping_cart_link")).click();

//            Thread.sleep(2000);

  //          System.out.println("Cart Opened Successfully");

    //    } catch (Exception e) {
      //      e.printStackTrace();
        //}

 //       driver.quit();

   //     System.out.println("Browser Closed");
   // }
//}

package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class App {

    public static void main(String[] args) {

        // Path to the chromedriver installed on your Ubuntu VM
        System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");

        ChromeOptions options = new ChromeOptions();
        
        // Essential flags for running in a Jenkins/Ubuntu VM environment
        options.addArguments("--headless"); // Runs without a GUI
        options.addArguments("--no-sandbox"); // Overcomes security constraints in Linux
        options.addArguments("--disable-dev-shm-usage"); // Prevents memory issues in Docker/VMs
        options.addArguments("--window-size=1920,1080"); // Sets a standard resolution for headless mode

        WebDriver driver = new ChromeDriver(options);

        try {
            System.out.println("Starting Selenium Test in Headless Mode...");

            // Open website
            driver.get("https://www.saucedemo.com/");

            // Login
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            Thread.sleep(2000);
            System.out.println("Login Successful");

            // Add product to cart
            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
            System.out.println("Product Added to Cart");

            Thread.sleep(1000);

            // Open cart
            driver.findElement(By.className("shopping_cart_link")).click();
            System.out.println("Cart Opened Successfully");
            
            Thread.sleep(1000);
            
            // Optional: Verify we are in the cart
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Final URL: " + currentUrl);

        } catch (Exception e) {
            System.err.println("An error occurred during execution:");
            e.printStackTrace();
        } finally {
            // Always close the driver to free up VM resources
            if (driver != null) {
                driver.quit();
                System.out.println("Driver closed.");
            }
        }
    }
}
