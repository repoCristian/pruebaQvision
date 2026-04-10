#language: es


  Característica: Autenticación de usuario

    Antecedentes:
      Dado que el usuario se encuentra en el sitio de bonbonite

    @logIn
    Escenario: : Inicio de sesión exitoso con datos válidos
      Cuando se dirige a cuenta he ingresa la cedula "01234" y la contraseña "12345678"
      Entonces debería ver el mensaje de bienvenida