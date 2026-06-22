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

public class ejer19 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            escribirLog("--------------------------------------");
            escribirLog(LocalDateTime.now() + " Inicio de prueba");

            driver.get("https://www.demoblaze.com");

            escribirLog("Página Demoblaze abierta");

            // Seleccionar producto
            WebElement producto = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.linkText("Samsung galaxy s6"))
            );

            producto.click();

            escribirLog("Producto Samsung galaxy s6 seleccionado");

            // Esperar página del producto
            WebElement addCart = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.linkText("Add to cart"))
            );

            captura(driver, "01_producto");

            escribirLog("Página del producto capturada");

            // Captura del botón
            capturaElemento(addCart, "02_boton_add_to_cart");

            escribirLog("Botón Add to cart capturado");

            // Clic en Add to cart
            addCart.click();

            escribirLog("Botón Add to cart presionado");

            // Esperar alerta
            Alert alerta = wait.until(
                    ExpectedConditions.alertIsPresent()
            );

            escribirLog("Alerta detectada");

            String textoAlerta = alerta.getText();

            System.out.println("Texto alerta: " + textoAlerta);

            escribirLog("Texto alerta: " + textoAlerta);

            // Aceptar alerta
            alerta.accept();

            escribirLog("Alerta aceptada");

            Thread.sleep(2000);

            // Captura después de cerrar alerta
            captura(driver, "03_alerta_aceptada");

            escribirLog("Captura realizada después de aceptar la alerta");

            escribirLog(LocalDateTime.now() + " Fin de prueba");

            System.out.println("Ejercicio 19 finalizado correctamente");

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
                new File("evidencias/ejercicio19/" + nombre + ".png");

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
                new File("evidencias/ejercicio19/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    // ================= LOG =================

    public static void escribirLog(String mensaje) {

        try {

            File carpeta = new File("evidencias/ejercicio19");

            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            FileWriter fw =
                    new FileWriter(
                            "evidencias/ejercicio19/ejercicio19.log",
                            true);

            fw.write(mensaje + "\n");

            fw.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}