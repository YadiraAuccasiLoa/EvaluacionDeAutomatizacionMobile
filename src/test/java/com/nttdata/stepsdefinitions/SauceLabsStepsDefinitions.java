package com.examen.stepsdefinitions;

import com.examen.screens.ShopScreen;
import com.examen.steps.SauceLabsSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import org.junit.Assert;

// Clase que define la conexión entre los pasos Gherkin y la lógica de automatización
public class SauceLabsStepsDefinitions {

    // Guardar la cantidad seleccionada para su validación posterior
    int cantidadEsperada = 0;

    // Guardar el nombre del producto seleccionado
    String productoEsperado = "";

    @Steps
    SauceLabsSteps sauceLabsSteps;

    // Valida que la aplicación haya iniciado correctamente
    @Given("estoy en la aplicación de SauceLabs")
    public void validarInicioAplicacion() {
        sauceLabsSteps.validarCargaAplicacion();
    }

    // Valida que los productos se muestren en la galería
    @And("valido que carguen correctamente los productos en la galeria")
    public void validarCargaDeProductos() {
        sauceLabsSteps.validarProductosVisibles();
    }

    // Selecciona producto y cantidad, y agrega al carrito
    @When("agrego {int} del siguiente producto {string}")
    public void agregarProductoConCantidad(int cantidad, String nombreProducto) {
        cantidadEsperada = cantidad;
        productoEsperado = nombreProducto;

        sauceLabsSteps.seleccionarProducto(nombreProducto);
        sauceLabsSteps.ajustarCantidad(cantidad);
        sauceLabsSteps.agregarAlCarrito();
    }

    // Valida que el carrito se haya actualizado correctamente
    @Then("valido el carrito de compra actualice correctamente")
    public void validarActualizacionCarrito() {
        sauceLabsSteps.ingresarCarrito();
        sauceLabsSteps.validarProductoCarrito(productoEsperado);
        sauceLabsSteps.validarCantidadCarrito(cantidadEsperada);
    }
}
