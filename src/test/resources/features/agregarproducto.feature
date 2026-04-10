# language: es

Característica: Agregar producto de la categoria zapatos

  Antecedentes: Autenticación de usuario
    Dado que el usuario se encuentra en el sitio de bonbonite
    Cuando se dirige a cuenta he ingresa la cedula "01234" y la contraseña "12345678"
    Entonces debería ver el mensaje de bienvenida

    @zapatos
    Escenario: agregar un zapato al carrito
      Dado que el usuario navega por el modulo de zapatos
      Cuando selecciona producto con su talla para luego añadirlo al carrito
      Entonces el producto debe aparecer en el carrito de compras