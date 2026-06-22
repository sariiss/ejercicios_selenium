package com.sena;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;

public class ejer11 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            escribirLog("--------------------------------------");
            escribirLog("Inicio de la prueba");

            // Página inicial
            driver.get("https://www.demoblaze.com");

            Thread.sleep(2000);

            captura(driver, "01_pagina_inicial");

            escribirLog("Página principal abierta");

            // Captura individual botón Cart
            WebElement btnCart =
                    driver.findElement(By.id("cartur"));

            capturaElemento(btnCart, "02_boton_cart");

            escribirLog("Botón Cart encontrado");

            // Ingreso al carrito
            btnCart.click();

            escribirLog("Ingreso al carrito realizado");

            Thread.sleep(2000);

            captura(driver, "03_ingreso_carrito");

            // Tabla carrito
            WebElement tablaCarrito =
                    driver.findElement(
                            By.className("table-responsive"));

            capturaElemento(tablaCarrito, "04_tabla_carrito");

            escribirLog("Tabla del carrito encontrada");

            // Captura carrito vacío
            captura(driver, "05_carrito_vacio");

            // Verificación
            String textoTabla = tablaCarrito.getText();

            if (textoTabla.trim().isEmpty()) {

                escribirLog("No se encontraron productos agregados");

                System.out.println("Carrito vacío");

            } else {

                escribirLog("Existen productos en el carrito");

                System.out.println("Hay productos");
            }

            escribirLog("Prueba finalizada correctamente");

            System.out.println("Ejercicio 11 finalizado");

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
                new File("evidencias/ejercicio11/" + nombre + ".png");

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
                new File("evidencias/ejercicio11/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    // ================= LOG =================

    public static void escribirLog(String mensaje) {

        try {

            File carpeta =
                    new File("evidencias/ejercicio11");

            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            FileWriter fw =
                    new FileWriter(
                            "evidencias/ejercicio11/ejercicio11.log",
                            true);

            fw.write(mensaje + "\n");

            fw.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}