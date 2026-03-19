package com.nttdata.steps;

import com.nttdata.screens.ShopScreen;
import org.junit.Assert;

// Clase que contiene las acciones que se usarán en los Steps del escenario
public class SauceLabsSteps {
    // Objeto de la clase ShopScreen para usar los métodos de la pantalla
    ShopScreen shopScreen;

    // Validar que la aplicación haya cargado correctamente
    public void validarCargaAplicacion() {
        shopScreen.validarPantallaPrincipal();
    }

    // Validar que existan productos visibles en la galería
    public void validarProductosVisibles() {
        Assert.assertTrue(shopScreen.obtenerCantidadDeProductos() > 0);
    }

    // Seleccionar un producto usando su nombre
    public void seleccionarProducto(String nombreProducto) {
        shopScreen.seleccionarProductoPorNombre(nombreProducto);
    }

    // Ajustar la cantidad de unidades a comprar
    public void ajustarCantidad(int cantidad) {
        shopScreen.ajustarCantidadProducto(cantidad);
    }

    // Agregar el producto seleccionado al carrito
    public void agregarAlCarrito() {
        shopScreen.agregarProductoAlCarrito();
    }

    // Ingresar al carrito de compras
    public void ingresarCarrito() {
        shopScreen.abrirCarrito();
    }

    // Validar que el producto en el carrito sea el esperado
    public void validarProductoCarrito(String nombreProducto) {
        shopScreen.validarProductoEnCarrito(nombreProducto);
    }

    // Validar que la cantidad en el carrito sea la esperada
    public void validarCantidadCarrito(int cantidad) {
        shopScreen.validarCantidadEnCarrito(cantidad);
    }
}
