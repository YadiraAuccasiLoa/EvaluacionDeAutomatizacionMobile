# ===============================================================
# Feature: MyDemoApp
# Automatiza la prueba de regresión para validar que el carrito
# se actualice correctamente al agregar productos.
# ===============================================================
Feature: MyDemoApp

  # =============================================================
  # Scenario Outline: Validar carrito
  # Verifica que al agregar un producto, el carrito se actualice.
  # Se ejecuta para cada producto de los Examples.
  # =============================================================
  @testMyDemoApp
  Scenario Outline: Validar que el carrito actualice correctamente al agregar <PRODUCTO>
    Given estoy en la aplicación de SauceLabs
    And valido que carguen correctamente los productos en la galeria
    When agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Then valido el carrito de compra actualice correctamente
    Examples:
      | PRODUCTO                  | UNIDADES |
      | Sauce Labs Backpack       | 1        |
      | Sauce Labs Bolt - T-Shirt | 1        |
      | Sauce Labs Bike Light     | 2        |