package com.bonbo.ui.micuenta;

import net.serenitybdd.screenplay.targets.Target;

public class MiCuentaUi {
    public static final Target BTN_MENU_ESCRITORIO = Target.the("botón menu amburguesa").locatedBy("#toggle-desktop-menu");

    public static final Target BTN_MI_CUENTA = Target.the("opcion de mi cuenta").locatedBy("//a[normalize-space()='Mi cuenta']");
}
