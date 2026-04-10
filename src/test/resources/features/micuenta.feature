# language: es

  Característica: Modificacion de datos en mi cuenta

    Antecedentes: Autentizar informacion de usuario
      Dado que el usuario se encuentra en el sitio de bonbonite
      Cuando se dirige a cuenta he ingresa la cedula "01234" y la contraseña "12345678"
      Entonces debería ver el mensaje de bienvenida

      @miCuenta
      Esquema del escenario: : actualizar informacion de la cuenta
        Dado que el usuario se dirige a los datos de su cuenta
        Cuando el usuario actualiza su apellido
          | Apellido   |
          | <apellido> |
        Entonces se deben mostrar el mensaje Datos personales actualizados correctamente

        Ejemplos:
          | apellido    |
          | MI APELLIDO |