package com.nttdata.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

// Clase que representa la pantalla de la tienda y contiene sus elementos y acciones
public class ShopScreen extends PageObject {
    // Objeto para manejar esperas explícitas en la app
    WebDriverWait wait;

    public ShopScreen(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ====================== ELEMENTOS ======================

    // Título de la pantalla de productos
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productsHeader;

    // Lista de productos visibles
    @AndroidFindBy(xpath = "//androidx.recyclerview.widget.RecyclerView[@content-desc='Displays all products of catalog']/android.view.ViewGroup")
    private List<WebElement> productList;

    // Cantidad mostrada del producto seleccionado
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noTV")
    private WebElement displayedQuantity;

    // Botón para aumentar la cantidad del producto
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/plusIV")
    private WebElement btnIncreaseQuantity;

    // Botón Agregar al carrito
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement btnAddToCart;

    // Botón para abrir el carrito de compras
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartRL")
    private WebElement btnShoppingCart;

    // Nombre del producto en el carrito
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/titleTV")
    private WebElement cartProductName;

    // Imagen del producto cargada
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Displays selected product']")
    private WebElement loadedProductImage;

    // Validar que la pantalla principal de productos haya cargado correctamente
    public void validarPantallaPrincipal(){
        wait.until(ExpectedConditions.visibilityOf(productsHeader));
    }

    // Obtener la cantidad de productos visibles en la galería
    public int obtenerCantidadDeProductos(){
        wait.until(ExpectedConditions.visibilityOf(productsHeader));
        return productList.size();
    }

    // Seleccionar un producto de la lista usando su nombre
    public void seleccionarProductoPorNombre(String nombreProducto) {
        String xpathBase = "//android.widget.ImageView[@content-desc='%s']";
        String xpathProducto = String.format(xpathBase, nombreProducto);

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathProducto)));
        find(By.xpath(xpathProducto)).click();

        wait.until(ExpectedConditions.elementToBeClickable(loadedProductImage));
    }

    // Ajustar la cantidad de unidades del producto a comprar
    public void ajustarCantidadProducto(int cantidad) {
        // Realizar scroll hasta encontrar la sección de cantidad
        getDriver().findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"1\"))"));

        wait.until(ExpectedConditions.visibilityOf(displayedQuantity));

        int cantidadActual = Integer.parseInt(displayedQuantity.getText().trim());

        // Incrementar la cantidad hasta alcanzar la deseada
        for (int i = cantidadActual; i < cantidad; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(btnIncreaseQuantity));
            btnIncreaseQuantity.click();
        }
    }

    // Agregar el producto seleccionado al carrito
    public void agregarProductoAlCarrito() {
        wait.until(ExpectedConditions.elementToBeClickable(btnAddToCart));
        btnAddToCart.click();
    }

    // Abrir el carrito de compras
    public void abrirCarrito() {
        wait.until(ExpectedConditions.elementToBeClickable(btnShoppingCart));
        btnShoppingCart.click();
    }

    // Validar que el producto agregado en el carrito sea el correcto
    public void validarProductoEnCarrito(String nombreEsperado) {
        wait.until(ExpectedConditions.visibilityOf(cartProductName));
        Assert.assertEquals(nombreEsperado, cartProductName.getText().trim());


    }

    // Validar que la cantidad del producto en el carrito sea la correcta
    public void validarCantidadEnCarrito(int cantidadEsperada) {
        wait.until(ExpectedConditions.visibilityOf(displayedQuantity));
        Assert.assertEquals(String.valueOf(cantidadEsperada), displayedQuantity.getText().trim());
    }
}
