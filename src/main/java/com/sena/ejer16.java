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

public class ejer16 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            escribirLog("--------------------------------------");
            escribirLog(LocalDateTime.now() + " Inicio de prueba");

            driver.get("https://www.wikipedia.org");

            escribirLog("Página Wikipedia abierta");

            // Campo búsqueda
            WebElement buscar = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("searchInput"))
            );

            escribirLog("Campo de búsqueda encontrado");

            buscar.sendKeys("Software testing");

            escribirLog("Texto 'Software testing' ingresado");

            captura(driver, "01_busqueda_ingresada");

            buscar.sendKeys(Keys.ENTER);

            escribirLog("Búsqueda ejecutada");

            // Esperar carga del artículo
            WebElement titulo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("firstHeading"))
            );

            captura(driver, "02_articulo_cargado");

            escribirLog("Artículo cargado correctamente");

            // Título
            capturaElemento(titulo, "03_titulo");

            escribirLog("Título capturado");

            // Primer párrafo
            WebElement primerParrafo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("(//div[@id='mw-content-text']//p[normalize-space()])[1]"))
            );

            capturaElemento(primerParrafo, "04_primer_parrafo");

            escribirLog("Primer párrafo capturado");

            // Tabla lateral (si existe)
            try {

                WebElement tabla = driver.findElement(
                        By.xpath("//table[contains(@class,'infobox')]")
                );

                capturaElemento(tabla, "05_tabla_lateral");

                escribirLog("Tabla lateral encontrada y capturada");

            } catch (Exception e) {

                escribirLog("No se encontró tabla lateral");

                System.out.println("No se encontró tabla lateral");
            }

            escribirLog(LocalDateTime.now() + " Fin de prueba");

            System.out.println("Ejercicio 16 finalizado correctamente");

        } catch (Exception e) {

            escribirLog("ERROR: " + e.getMessage());

            e.printStackTrace();

        } finally {

            driver.quit();
        }
    }

    // ================= CAPTURA GENERAL =================

    public static void captura(WebDriver driver, String nombre)
            throws IOException {

        File origen =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        File destino =
                new File("evidencias/ejercicio16/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    // ================= CAPTURA ELEMENTO =================

    public static void capturaElemento(WebElement elemento,
                                       String nombre)
            throws IOException {

        File origen =
                elemento.getScreenshotAs(OutputType.FILE);

        File destino =
                new File("evidencias/ejercicio16/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    // ================= LOG =================

    public static void escribirLog(String mensaje) {

        try {

            File carpeta = new File("evidencias/ejercicio16");

            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            FileWriter fw =
                    new FileWriter(
                            "evidencias/ejercicio16/ejercicio16.log",
                            true);

            fw.write(mensaje + "\n");

            fw.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}