package com.bonbo.ui.registro;

import net.serenitybdd.screenplay.targets.Target;

public class IrOpcionRegistro_01 {

    public static final Target TXT_PRODUCTS = Target.the("message products")
            .locatedBy("//span[@data-test='title']");

    public static final Target BTN_CUENTA = Target.the("selecciono la cuenta")
            .locatedBy("(//a[@class='hover:opacity-70 transition-all'])[1]");

    public static final Target BTN_REGISTRARSE = Target.the("boton registro")
            .locatedBy("//span[@id='show_register']");



}
