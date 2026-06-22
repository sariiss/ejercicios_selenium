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

public class ejer14 {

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

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//img[contains(@alt,'company-branding')]")
            ));

            // Captura general
            captura(driver, "01_login_completo");

            // Logo
            WebElement logo = driver.findElement(
                    By.xpath("//img[contains(@alt,'company-branding')]"));
            escribirLog("Logo encontrado");
            capturaElemento(logo, "02_logo");

            // Usuario
            WebElement usuario = driver.findElement(By.name("username"));
            escribirLog("Campo usuario encontrado");
            capturaElemento(usuario, "03_campo_usuario");

            // Password
            WebElement password = driver.findElement(By.name("password"));
            escribirLog("Campo password encontrado");
            capturaElemento(password, "04_campo_password");

            // Botón login
            WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
            escribirLog("Botón login encontrado");
            capturaElemento(login, "05_boton_login");

            // Forgot password (CORREGIDO)
            WebElement forgot = wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.xpath("//p[contains(@class,'orangehrm-login-forgot-header')]")
                    )
            );

            escribirLog("Texto forgot password encontrado");
            capturaElemento(forgot, "06_forgot_password");

            escribirLog(LocalDateTime.now() + " Fin de prueba");

            System.out.println("Ejercicio 14 finalizado correctamente");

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

        File destino = new File("evidencias/ejercicio14/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    // ================= CAPTURA ELEMENTO =================
    public static void capturaElemento(WebElement elemento, String nombre) throws IOException {

        File origen = elemento.getScreenshotAs(OutputType.FILE);

        File destino = new File("evidencias/ejercicio14/" + nombre + ".png");

        destino.getParentFile().mkdirs();

        FileUtils.copyFile(origen, destino);
    }

    // ================= LOG =================
    public static void escribirLog(String mensaje) {

        try {

            File carpeta = new File("evidencias/ejercicio14");

            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            FileWriter fw = new FileWriter(
                    "evidencias/ejercicio14/ejercicio14.log",
                    true
            );

            fw.write(mensaje + "\n");
            fw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}