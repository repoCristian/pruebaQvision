package com.bonbo.ui.cinturones;

import net.serenitybdd.screenplay.targets.Target;

public class CinturonesUi {

    public static final Target BTN_CINTURONES = Target.the("botón cinturones")
            .locatedBy("//li[@id='menu-item-9']//a[normalize-space()='Cinturones']");

    public static final Target BTN_FILTRO = Target.the("botón filtro")
            .locatedBy("//button[@id='toggle-filters']");

    public static final Target CHE_PRECIO= Target.the("checkbox precio menos a 50mil")
            .locatedBy("//label[@for='precio-1']//span[@class='custom-checkbox-ui']");

    public static final Target BTN_FILTRAR = Target.the("botón filtrar")
            .locatedBy("//a[@id='filtrar_button']");

    public static final Target TXT_NO_PRODUCTOS = Target.the("texto no existencia de productos")
            .locatedBy("//div[@class='woocommerce-info']");
}
