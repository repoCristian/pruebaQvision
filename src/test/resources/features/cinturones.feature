# language: es

Característica: Modificacion de datos

  Antecedentes: Autenticación de usuario
    Dado que el usuario se encuentra en el sitio de bonbonite
    Cuando se dirige a cuenta he ingresa la cedula "01234" y la contraseña "12345678"
    Entonces debería ver el mensaje de bienvenida

    @cinturones
    Escenario:
      Dado que el usuario se dirige a la sección Cinturones
      Cuando filtra por precio menor a cincuenta mil
      Entonces el sistema debe mostrar que No se han encontrado productos que coincidan con tu selección
