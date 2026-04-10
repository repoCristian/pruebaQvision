# language: es

Característica: bono regalo

  Antecedentes: Autenticación de usuario
    Dado que el usuario se encuentra en el sitio de bonbonite
    Cuando se dirige a cuenta he ingresa la cedula "01234" y la contraseña "12345678"
    Entonces debería ver el mensaje de bienvenida

    @bonoRegalo
    Escenario: validar bono de regalo
      Dado que el cliente ingresa al módulo de Bonos de regalo
      Cuando elige el valor del bono para añadirlo al carrito
      Entonces debe aparecer el mensaje bono de regalo en el carrito