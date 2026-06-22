package com.sena;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;

public class ejer12 {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            escribirLog("Inicio de prueba");

            driver.get("https://www.demoblaze.com");

            escribirLog("Página Demoblaze abierta");

            // Producto
            driver.findElement(By.linkText("Samsung galaxy s6")).click();

            escribirLog("Producto Samsung Galaxy S6 seleccionado");

            Thread.sleep(2000);

            captura(driver, "01_producto");

            driver.findElement(By.linkText("Add to cart")).click();

            Thread.sleep(2000);

            Alert alertaProducto = driver.switchTo().alert();

            escribirLog("Producto agregado al carrito");

            alertaProducto.accept();

            // Carrito
            driver.findElement(By.id("cartur")).click();

            escribirLog("Carrito abierto");

            Thread.sleep(2000);

            captura(driver, "02_carrito");

            // Formulario
            driver.findElement(By.xpath("//button[text()='Place Order']")).click();

            escribirLog("Formulario de compra abierto");

            Thread.sleep(2000);

            captura(driver, "03_formulario");

            WebElement formulario =
                    driver.findElement(By.id("orderModal"));

            capturaElemento(formulario, "04_modal_compra");



            // Comprar sin datos
            escribirLog("Intento de compra sin diligenciar campos");

            driver.findElement(
                            By.xpath("//button[text()='Purchase']"))
                    .click();

            Thread.sleep(2000);

            // Alerta
            Alert alerta = driver.switchTo().alert();

            escribirLog("Intento fallido de compra");
            escribirLog("Mensaje alerta: " + alerta.getText());
            escribirLog("Alerta mostrada correctamente");


            System.out.println(alerta.getText());

            alerta.accept();

            escribirLog("Prueba finalizada");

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
                new File("evidencias/ejercicio12/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    public static void capturaElemento(WebElement elemento,
                                       String nombre)
            throws IOException {

        File origen =
                elemento.getScreenshotAs(OutputType.FILE);

        File destino =
                new File("evidencias/ejercicio12/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    public static void escribirLog(String mensaje) {

        try {

            File carpeta = new File("evidencias/ejercicio12");

            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            FileWriter fw =
                    new FileWriter(
                            "evidencias/ejercicio12/ejercicio12.logs",
                            true);

            fw.write(mensaje + "\n");

            fw.close();

        } catch (IOException e) {

            e.printStackTrace();

        }
    }
}
