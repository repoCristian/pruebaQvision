package com.bonbo.ui.bonoregalo;

import net.serenitybdd.screenplay.targets.Target;

public class BonoRegaloUi {

    public static final Target BTN_MENU = Target.the("botón menu")
            .locatedBy("#toggle-desktop-menu");

    public static final Target BTN_BONOS_REGALO = Target.the("botón bonos regalo")
            .locatedBy("//a[@href='https://www.bon-bonite.com/producto/bono-de-regalo/']");

    public static final Target BTN_VALOR = Target.the("botón valor regalo")
            .locatedBy("//button[normalize-space()='$50.000']");

    public static final Target BTN_COMPRAR = Target.the("botón comprar")
            .locatedBy("//a[contains(@class,'font-semibold text-sm text-center transition-all hover:bg-black hover:text-white')]");

    public static final Target TXT_CONFIRMACION_BONO = Target.the("texto donde se confirma el bono regalo")
            .locatedBy("//td[contains(@class,'product-name w-5/12 lg:w-auto')]//a[contains(@class,'')][normalize-space()='Bono de regalo - $50.000']");



}
