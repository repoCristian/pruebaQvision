package com.bonbo.ui.login;

import net.serenitybdd.screenplay.targets.Target;

public class RealizarLoginUi {

    public static final Target INP_LOGIN_CEDULA = Target.the("input cedula")
            .locatedBy("//input[@id='username']");

    public static final Target INP_LOGIN_CONTRASEÑA = Target.the("input contraseña")
            .locatedBy("//input[@id='password']");

    public static final Target BTN_INICIAR_SESION = Target.the("botón iniciar sesion")
            .locatedBy("//button[@name='login']");
}
