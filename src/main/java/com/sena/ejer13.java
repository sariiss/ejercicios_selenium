package com.sena;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

public class ejer13 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            escribirLog("--------------------------------------");
            escribirLog(LocalDateTime.now() + " Inicio de prueba");

            driver.get("https://automationexercise.com");

            escribirLog("Página Automation Exercise abierta");

            // Entrar a Products
            driver.findElement(By.xpath("//a[contains(text(),'Products')]")).click();

            escribirLog("Página Products abierta");

            Thread.sleep(2000);

            captura(driver, "01_pagina_products");

            // Campo búsqueda
            WebElement campoBusqueda =
                    driver.findElement(By.id("search_product"));

            escribirLog("Campo búsqueda encontrado");

            capturaElemento(campoBusqueda, "02_campo_busqueda");

            campoBusqueda.sendKeys("ProductoXYZ123");

            escribirLog("Texto ProductoXYZ123 ingresado");

            // Botón búsqueda
            WebElement botonBuscar =
                    driver.findElement(By.id("submit_search"));

            escribirLog("Botón Search encontrado");

            capturaElemento(botonBuscar, "03_boton_busqueda");

            JavascriptExecutor js = (JavascriptExecutor) driver;

            js.executeScript("arguments[0].click();", botonBuscar);

            escribirLog("Botón Search presionado");

            Thread.sleep(3000);

            // Resultado búsqueda
            captura(driver, "04_resultado_busqueda");

            escribirLog("Resultados de búsqueda mostrados");

            // Zona resultados
            WebElement resultados =
                    driver.findElement(By.xpath("//div[@class='features_items']"));

            escribirLog("Zona de resultados encontrada");

            captura(driver, "05_zona_resultados");

            escribirLog("La búsqueda no devolvió coincidencias visibles");

            escribirLog(LocalDateTime.now() + " Fin de prueba");

            System.out.println("Ejercicio 13 finalizado");

        } catch (Exception e) {

            escribirLog("ERROR: " + e.getMessage());

            e.printStackTrace();

        } finally {

            driver.quit();

        }
    }

    public static void captura(WebDriver driver, String nombre)
            throws IOException {

        File origen =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        File destino =
                new File("evidencias/ejercicio13/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    public static void capturaElemento(WebElement elemento,
                                       String nombre)
            throws IOException {

        File origen =
                elemento.getScreenshotAs(OutputType.FILE);

        File destino =
                new File("evidencias/ejercicio13/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    public static void escribirLog(String mensaje) {

        try {

            File carpeta = new File("evidencias/ejercicio13");

            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            FileWriter fw =
                    new FileWriter(
                            "evidencias/ejercicio13/ejercicio13.logs",
                            true);

            fw.write(mensaje + "\n");

            fw.close();

        } catch (IOException e) {

            e.printStackTrace();

        }
    }
}