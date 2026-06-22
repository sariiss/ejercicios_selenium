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

public class ejer15 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            escribirLog("--------------------------------------");
            escribirLog(LocalDateTime.now() + " Inicio de prueba");

            driver.get("https://opensource-demo.orangehrmlive.com");

            escribirLog("Página OrangeHRM abierta");

            // Captura login inicial
            captura(driver, "01_login");

            // Usuario
            WebElement usuario = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("username"))
            );

            WebElement password = driver.findElement(By.name("password"));

            escribirLog("Campos de login encontrados");

            usuario.sendKeys("Admin");
            password.sendKeys("admin123");

            escribirLog("Credenciales ingresadas");

            captura(driver, "02_datos_ingresados");

            // Botón login
            WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
            loginBtn.click();

            escribirLog("Login ejecutado");

            // Dashboard
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//h6[contains(text(),'Dashboard')]")
                    )
            );

            captura(driver, "03_dashboard");

            escribirLog("Dashboard cargado correctamente");

            // Menú lateral
            WebElement menu = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.className("oxd-sidepanel")
                    )
            );

            capturaElemento(menu, "04_menu_lateral");

            escribirLog("Menú lateral encontrado");

            escribirLog(LocalDateTime.now() + " Fin de prueba");

            System.out.println("Ejercicio 15 finalizado correctamente");

        } catch (Exception e) {

            escribirLog("ERROR: " + e.getMessage());
            e.printStackTrace();

        } finally {

            driver.quit();
        }
    }

    // ================= CAPTURA GENERAL =================
    public static void captura(WebDriver driver, String nombre) throws IOException {

        File origen = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        File destino = new File("evidencias/ejercicio15/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    // ================= CAPTURA ELEMENTO =================
    public static void capturaElemento(WebElement elemento, String nombre) throws IOException {

        File origen = elemento.getScreenshotAs(OutputType.FILE);

        File destino = new File("evidencias/ejercicio15/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    // ================= LOG =================
    public static void escribirLog(String mensaje) {

        try {

            File carpeta = new File("evidencias/ejercicio15");

            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            FileWriter fw = new FileWriter(
                    "evidencias/ejercicio15/ejercicio15.log",
                    true
            );

            fw.write(mensaje + "\n");
            fw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}