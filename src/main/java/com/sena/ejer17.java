package com.sena;
import java.time.LocalDateTime;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ejer17 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://www.wikipedia.org");

            captura(driver, "inicio");

            WebElement buscar =
                    driver.findElement(By.id("searchInput"));

            buscar.sendKeys("Selenium");

            captura(driver, "busqueda");

            buscar.sendKeys(Keys.ENTER);

            Thread.sleep(3000);

            captura(driver, "resultado");

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            driver.quit();

        }
    }

    public static void captura(WebDriver driver, String nombre)
            throws IOException {

        String fecha =
                LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

        File origen =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        File destino =
                new File("evidencias/ejercicio17/" +
                        fecha + "_" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }
}
