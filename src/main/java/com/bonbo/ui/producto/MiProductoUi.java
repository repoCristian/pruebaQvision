package com.bonbo.ui.producto;

import net.serenitybdd.screenplay.targets.Target;

public class MiProductoUi {

    public static final Target BTN_ZAPATOS = Target.the("botón menu amburguesa")
            .locatedBy("//li[@id='menu-item-10']//a[normalize-space()='Zapatos']");

    public static final Target TIPO_ZAPATO = Target.the("seleccion de zapato")
            .locatedBy("#image-1021106");

    public static final Target BTN_TALLA = Target.the("selecciono talla")
            .locatedBy("//button[normalize-space()='35']");

    public static final Target BTN_COMPRAR_AHORA = Target.the("botón comprar ahora")
            .locatedBy("//a[normalize-space()='Comprar Ahora']");

    public static final Target TXT_PRECIO = Target.the("aparece el texto precio en el carrito")
            .locatedBy("//th[normalize-space()='Precio']");

}
