package com.sena;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

public class ejer18 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            escribirLog("--------------------------------------");
            escribirLog(LocalDateTime.now() + " Inicio de prueba");

            visitar(driver, wait, "Java", "01_java");
            visitar(driver, wait, "Selenium", "02_selenium");
            visitar(driver, wait, "Software testing", "03_software_testing");
            visitar(driver, wait, "Test automation", "04_test_automation");
            visitar(driver, wait, "Quality assurance", "05_quality_assurance");

            escribirLog(LocalDateTime.now() + " Fin de prueba");

            System.out.println("Ejercicio 18 finalizado correctamente");

        } catch (Exception e) {

            escribirLog("ERROR: " + e.getMessage());

            e.printStackTrace();

        } finally {

            driver.quit();

        }
    }

    public static void visitar(WebDriver driver,
                               WebDriverWait wait,
                               String termino,
                               String nombreCaptura)
            throws Exception {

        driver.get("https://www.wikipedia.org");

        escribirLog("Página Wikipedia abierta");

        WebElement buscar = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("searchInput"))
        );

        escribirLog("Búsqueda iniciada: " + termino);

        buscar.sendKeys(termino);
        buscar.sendKeys(Keys.ENTER);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("firstHeading"))
        );

        captura(driver, nombreCaptura);

        escribirLog("Captura generada: " + nombreCaptura + ".png");
    }

    public static void captura(WebDriver driver, String nombre)
            throws IOException {

        File origen =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        File destino =
                new File("evidencias/ejercicio18/" +
                        nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    public static void escribirLog(String mensaje) {

        try {

            File carpeta = new File("evidencias/ejercicio18");

            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            FileWriter fw =
                    new FileWriter(
                            "evidencias/ejercicio18/ejercicio18.log",
                            true);

            fw.write(mensaje + "\n");

            fw.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}