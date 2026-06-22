package com.sena;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ejerciciosUnoAlDiez{
    static WebDriver driver;

    public static void capturar (String nombre) throws Exception {

        File carpeta = new File("evidencias");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File("evidencias/" + nombre + ".png");
        FileHandler.copy(origen, destino);
    }



    public static void capturarElemento(WebElement elemento, String nombre) throws Exception {

        File carpeta = new File("evidencias");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        File origen = elemento.getScreenshotAs(OutputType.FILE);
        File destino = new File("evidencias/" + nombre + ".png");

        org.openqa.selenium.io.FileHandler.copy(origen, destino);
    }

    /* EJERCICIO 1

    public static void main(String[] args) throws Exception {

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        File Logs = new File("logs");
        if (!Logs.exists()) {
            Logs.mkdirs();
        }

        FileWriter log = new FileWriter("logs/ejecucionSegunda.logs", true);

        try{

            log.write("\n ----------------------------------------------------");
            log.write(LocalDateTime.now() + " Inicio de prueba \n");

            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com/");
            log.write("Pagina abierta correctamente \n");
            capturar("01_inicio");

            WebElement producto = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Samsung galaxy s6')]")));
            producto.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'Samsung galaxy s6')]")));
            log.write("Producto seleccionado \n");
            capturar("02-producto");


            WebElement botonAgregar =wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]")));
            botonAgregar.click();

            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            log.write("Producto agregado al carrito \n");
            capturar("03_producto_agregado");


            if (botonAgregar.isDisplayed()){
                log.write("Busqueda encontrada corectamente \n");
                System.out.println("Busqueda OK");
            }else{
                log.write("Busqueda no exitosa");
                System.out.println("Busqueda no OK");
            }

            log.write(LocalDateTime.now() + "  Prueba finalizada \n");
            log.write("===========================================");
        }finally {
            log.close();
            driver.quit();
        }
    }*/


    /*
     EJERCICIO 2
    public static void main(String[] args) throws Exception {

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        File Logs = new File("logs");
        if (!Logs.exists()) {
            Logs.mkdirs();
        }

        FileWriter log = new FileWriter("logs/ejecucionSegunda.logs", true);

        try{
            log.write("\n ----------------------------------------------------\n");
            log.write(LocalDateTime.now() + " Inicio de prueba \n");

            driver.manage().window().maximize();
            driver.get("https://automationexercise.com/products");
            log.write("Pagina de productos abierta correctamente \n");
            capturar("pagina_productos");


            WebElement txtBusqueda = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
            txtBusqueda.sendKeys("Dress");
            log.write("Busqueda inscrita en el input \n");
            capturar("busqueda_en_input");

            WebElement btnSend = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("submit_search")));
            btnSend.click();
            log.write("Boton presionado \n");
            capturar(" boton_presionado_busqueda");



            WebElement tituloResultados = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(), 'Searched Products')]")));
            capturar("capura_final");

            if (tituloResultados.isDisplayed()){
                log.write("Busqueda encontrada corectamente \n");
                System.out.println("Busqueda OK");
            }else{
                log.write("Busqueda no exitosa");
                System.out.println("Busqueda no OK");
            }

            log.write(LocalDateTime.now() + "Prueba finalizada \n");
            log.write("===========================================");
        }finally {
            log.close();
            driver.quit();
        }
    }
   */

    /*EJERCICIO 3

    public static void main(String[] args) throws Exception{

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        File Logs = new File("logs");
        if (!Logs.exists()) {
            Logs.mkdirs();
        }

        FileWriter log = new FileWriter("logs/ejecucionSegunda.logs", true);

        try {
            log.write("\n ----------------------------------------------------");
            log.write(LocalDateTime.now() + " Inicio de prueba \n");

            driver.manage().window().maximize();
            driver.get("https://opensource-demo.orangehrmlive.com");
            log.write("Pagina de orange abierta correctamente \n");
            capturar("pagina_orange");

            WebElement campoUsuario = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            campoUsuario.sendKeys("Admin");
            log.write("Ingeso de info a input Username\n");
            capturar("username_en_input");

            WebElement campoPassword = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
            campoPassword.sendKeys("1234");
            log.write("Ingeso de info a input Password\n");
            capturar("password_en_input");

            WebElement btnLogin = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(("button[type='submit']"))));
            log.write("Click boton Login\n");

            capturar("click_login");

            Thread.sleep(2000);
            capturar("error_de_credenciales");

        }finally {
            log.close();
            Thread.sleep(2000);
            driver.quit();
        }

    }
    */


    /*

     EJERCICIO 4
    public static void main(String[] args) throws Exception {

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        File logs = new File("logs");
        if (!logs.exists()) {
            logs.mkdirs();
        }

        FileWriter log = new FileWriter("logs/ejecucionWikipedia.logs", true);

        try {

            log.write("\n----------------------------------------------------\n");
            log.write(LocalDateTime.now() + " Inicio de prueba\n");

            driver.manage().window().maximize();

            driver.get("https://www.wikipedia.org/");
            log.write("URL cargada: https://www.wikipedia.org/\n");

            capturar("pagina_principal");

            String palabraBuscar = "Selenium";

            // Barra de búsqueda
            WebElement barraBusqueda = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("search"))
            );

            capturar("barra_busqueda");

            barraBusqueda.sendKeys(palabraBuscar);
            log.write("Palabra buscada: " + palabraBuscar + "\n");

            // Botón buscar
            WebElement botonBuscar = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("button[type='submit']")
                    )
            );

            capturar("boton_busqueda");

            botonBuscar.click();
            log.write("Click en botón buscar\n");

            // Resultado de búsqueda
            WebElement tituloArticulo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading"))
            );

            capturar("resultado_busqueda");

            String resultado = tituloArticulo.getText();

            log.write("Resultado encontrado: " + resultado + "\n");
            log.write("URL resultado: " + driver.getCurrentUrl() + "\n");

            capturar("titulo_articulo");

        } finally {

            log.write(LocalDateTime.now() + " Fin de prueba\n");
            log.close();

            Thread.sleep(2000);
            driver.quit();
        }

    }
    */

    /*
    EJERCICIO 5

    public static void main(String[] args) throws Exception {

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        File logs = new File("logs");
        if (!logs.exists()) {
            logs.mkdirs();
        }

        FileWriter log = new FileWriter("logs/demoblaze_carrito.log", true);

        try {

            log.write("\n----------------------------------------------------\n");
            log.write(LocalDateTime.now() + " Inicio de prueba\n");

            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com/");
            log.write("Pagina Demoblaze abierta correctamente\n");

            capturar("pagina_principal");

            //producto 1
            WebElement producto1 = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Samsung galaxy s6')]"))
            );
            capturar("producto_1");
            producto1.click();

            WebElement addCart1 = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]"))
            );
            addCart1.click();

            Thread.sleep(2000);
            driver.switchTo().alert().accept();

            log.write("Producto agregado: Samsung galaxy s6\n");

            capturar("producto_1_agregado");

            driver.findElement(By.id("nava")).click(); // volver home

            // producto 2
            WebElement producto2 = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Nokia lumia 1520')]"))
            );
            capturar("producto_2");
            producto2.click();

            WebElement addCart2 = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]"))
            );
            addCart2.click();

            Thread.sleep(2000);
            driver.switchTo().alert().accept();

            log.write("Producto agregado: Nokia lumia 1520\n");

            capturar("producto_2_agregado");

            // ir carrito
            WebElement cart = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("cartur"))
            );
            cart.click();

            Thread.sleep(2000);

            capturar("carrito_productos");

            // validacion productos
            java.util.List<WebElement> filas =
                    driver.findElements(By.xpath("//tr[@class='success']"));

            String productoCarrito1 = filas.get(0).getText();
            String productoCarrito2 = filas.get(1).getText();

            log.write("Producto en carrito 1: " + productoCarrito1 + "\n");
            log.write("Producto en carrito 2: " + productoCarrito2 + "\n");

            // total
            WebElement total = driver.findElement(By.id("totalp"));
            String valorTotal = total.getText();

            log.write("Total del carrito: " + valorTotal + "\n");

            capturar("total_carrito");

        } finally {

            log.write(LocalDateTime.now() + " Fin de prueba\n");
            log.close();

            Thread.sleep(2000);
            driver.quit();
        }
    }
    */

    /*

    EJERCICIO 6
    public static void main(String[] args) throws Exception {

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        File logs = new File("logs");
        if (!logs.exists()) {
            logs.mkdirs();
        }

        FileWriter log = new FileWriter("logs/contact_form.log", true);

        try {

            log.write("\n----------------------------------------------------\n");
            log.write(LocalDateTime.now() + " Inicio de prueba\n");

            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/");
            log.write("Pagina principal cargada\n");

            capturar("pagina_principal");

            // ir al form de contact us
            WebElement contactUs = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact us')]"))
            );

            capturar("boton_contact_us");
            contactUs.click();

            log.write("Ingreso a Contact Us\n");

            capturar("pagina_contacto");

            // campos de form

            WebElement nombre = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("name"))
            );
            nombre.sendKeys("Sofia Gonzalez");
            log.write("Campo nombre diligenciado\n");
            capturar("campo_nombre");

            WebElement email = driver.findElement(By.name("email"));
            email.sendKeys("sofia@gmail.com");
            log.write("Campo email diligenciado\n");
            capturar("campo_email");

            WebElement asunto = driver.findElement(By.name("subject"));
            asunto.sendKeys("Prueba Selenium Contact Form");
            log.write("Campo asunto diligenciado\n");
            capturar("campo_asunto");

            WebElement mensaje = driver.findElement(By.id("message"));
            mensaje.sendKeys("Este es un mensaje de prueba automatizado con Selenium.");
            log.write("Campo mensaje diligenciado\n");
            capturar("campo_mensaje");

            // btn enviar
            WebElement botonEnviar = driver.findElement(By.name("submit"));
            capturar("boton_enviar");

            botonEnviar.click();
            log.write("Formulario enviado\n");

            // alerta de confrimancion
            Thread.sleep(2000);
            driver.switchTo().alert().accept();

            capturar("mensaje_final");

            log.write("Mensaje de confirmacion capturado\n");

        } finally {

            log.write(LocalDateTime.now() + " Fin de prueba\n");
            log.close();

            Thread.sleep(2000);
            driver.quit();
        }
    }
*/

  /*
    //EJERCICIO 7

    public static void main(String[] args) throws Exception {

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        File logs = new File("logs");
        if (!logs.exists()) {
            logs.mkdirs();
        }

        FileWriter log = new FileWriter("logs/demoblaze_menu.log", true);

        try {

            log.write("\n----------------------------------------------------\n");
            log.write(LocalDateTime.now() + " Inicio de prueba\n");

            driver.manage().window().maximize();

            driver.get("https://www.demoblaze.com/");
            log.write("Pagina Demoblaze cargada\n");

            capturar("pagina_inicial");

            //home
            WebElement home = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Home')]"))
            );
            capturar("menu_home");
            home.click();
            log.write("Click en Home\n");
            capturar("home_seleccionado");

            //contacto
            WebElement contact = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact')]"))
            );

            contact.click();
            log.write("Click en Contact\n");

            capturar("contact_open");


            driver.findElement(By.id("recipient-email")).sendKeys("test@test.com");
            driver.findElement(By.id("recipient-name")).sendKeys("Sofia");
            driver.findElement(By.id("message-text")).sendKeys("Mensaje de prueba");

            log.write("Formulario Contact diligenciado\n");


            driver.findElement(By.xpath("//button[text()='Send message']")).click();

            log.write("Click en Send message\n");

            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.accept();

            // regresar al home
            driver.findElement(By.id("nava")).click();


            WebElement about = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'About us')]"))
            );
            capturar("menu_about");
            about.click();
            log.write("Click en About us\n");
            capturar("about_seleccionado");

            Thread.sleep(2000);
            WebElement closeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[@id='videoModal']//button[text()='Close']")
                    )
            );

            closeBtn.click();
            log.write("Modal About us cerrado\n");
            driver.findElement(By.id("nava")).click();


            WebElement cart = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("cartur"))
            );
            capturar("menu_cart");
            cart.click();
            log.write("Click en Cart\n");
            capturar("cart_seleccionado");

            driver.navigate().back();


            WebElement login = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("login2"))
            );
            capturar("menu_login");
            login.click();
            log.write("Click en Log in\n");
            capturar("login_seleccionado");

        } finally {

            log.write(LocalDateTime.now() + " Fin de prueba\n");
            log.close();

            Thread.sleep(2000);
            driver.quit();
        }
    }
*/

    /*
    //EJERCICIO 8
    public static void main(String[] args) throws Exception {

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        File logs = new File("logs");
        if (!logs.exists()) {
            logs.mkdirs();
        }

        FileWriter log = new FileWriter("logs/demoblaze_categoria.log", true);

        try {

            log.write("\n----------------------------------------------------\n");
            log.write(LocalDateTime.now() + " Inicio de prueba\n");

            driver.manage().window().maximize();

            driver.get("https://www.demoblaze.com/");
            log.write("Pagina Demoblaze cargada\n");

            capturar("pagina_inicial");

            // categoria
            String categoria = "Phones";

            WebElement categoriaLink = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//a[contains(text(),'" + categoria + "')]")
                    )
            );

            capturar("categoria_" + categoria);
            categoriaLink.click();

            log.write("Categoria seleccionada: " + categoria + "\n");


            Thread.sleep(2000);

            capturar("productos_" + categoria);

            // productos visibles
            List<WebElement> productos = driver.findElements(
                    By.xpath("//div[@id='tbodyid']/div")
            );

            int cantidad = productos.size();

            log.write("Cantidad de productos visibles: " + cantidad + "\n");

            WebElement primerProducto = productos.get(0);
            capturarElemento(primerProducto, "tarjeta_producto_" + categoria);

            log.write("Capturada tarjeta de producto\n");

        } finally {

            log.write(LocalDateTime.now() + " Fin de prueba\n");
            log.close();

            Thread.sleep(2000);
            driver.quit();
        }
    }
   */

    /*
    //EJERCICIO 9
    public static void main(String[] args) throws Exception {

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        File logs = new File("logs");
        if (!logs.exists()) {
            logs.mkdirs();
        }

        FileWriter log = new FileWriter("logs/automation_products.log", true);

        try {

            log.write("\n----------------------------------------------------\n");
            log.write(LocalDateTime.now() + " Inicio de prueba\n");

            driver.manage().window().maximize();

            driver.get("https://www.automationexercise.com/");
            log.write("Pagina principal cargada\n");

            capturar("pagina_inicio");

            // ir a productos
            WebElement productsBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//a[contains(text(),'Products')]")
                    )
            );

            productsBtn.click();
            log.write("Ingreso a Products\n");

            capturar("pagina_products");

            // productos
            List<WebElement> productos = wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(
                            By.className("product-image-wrapper")
                    )
            );

            int totalProductos = productos.size();

            log.write("Productos detectados: " + totalProductos + "\n");

            capturar("productos_completos");

            //tarjetas individuales
            for (int i = 0; i < 3; i++) {
                capturarElemento(productos.get(i), "producto_" + (i + 1));
            }

            // detalle producto
            WebElement primerProducto = productos.get(0);

            String nombre = primerProducto.findElement(By.tagName("p")).getText();
            String precio = primerProducto.findElement(By.tagName("h2")).getText();
            WebElement imagen = primerProducto.findElement(By.tagName("img"));

            log.write("Nombre producto: " + nombre + "\n");
            log.write("Precio producto: " + precio + "\n");

            capturarElemento(imagen, "imagen_producto");

            log.write("Imagen de producto capturada\n");

        } finally {

            log.write(LocalDateTime.now() + " Fin de prueba\n");
            log.close();

            Thread.sleep(2000);
            driver.quit();
        }
    }*/

    public static void main(String[] args) throws Exception {

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        File logs = new File("logs");
        if (!logs.exists()) {
            logs.mkdirs();
        }

        FileWriter log = new FileWriter("logs/demoblaze_signup.log", true);

        try {

            log.write("\n----------------------------------------------------\n");
            log.write(LocalDateTime.now() + " Inicio de registro de usuario\n");

            driver.manage().window().maximize();

            driver.get("https://www.demoblaze.com/");
            log.write("Pagina de inicio cargada\n");

            capturar("pagina_inicio");


            WebElement signupBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("signin2"))
            );

            capturar("boton_signup");
            signupBtn.click();

            log.write("Ingreso al formulario de registro\n");

            // formulario
            WebElement username = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("sign-username"))
            );

            username.sendKeys("usuario_prueba_01");
            log.write("Campo nombre ingresado\n");

            capturar("campo_nombre");

            WebElement email = driver.findElement(By.id("sign-password"));
            email.sendKeys("correo_prueba@mail.com");
            log.write("Campo correo ingresado\n");

            capturar("campo_email");

            WebElement signup = driver.findElement(By.xpath("//button[text()='Sign up']"));

            capturar("boton_sign_up");

            signup.click();

            log.write("Datos enviados al registro\n");

            // alerta de movilizaciones
            Thread.sleep(2000);
            Alert alert = driver.switchTo().alert();
            alert.accept();

            log.write("Registro finalizado (alert aceptada)\n");

        } finally {

            log.write(LocalDateTime.now() + " Fin del proceso de registro\n");
            log.close();

            Thread.sleep(2000);
            driver.quit();
        }
    }


}
