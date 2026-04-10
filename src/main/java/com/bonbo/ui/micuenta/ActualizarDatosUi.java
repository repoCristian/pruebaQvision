package com.bonbo.ui.micuenta;

import net.serenitybdd.screenplay.targets.Target;

public class ActualizarDatosUi {

    public static final Target BTN_DATOS = Target.the("botón datos")
            .locatedBy("//ul[@class='flex gap-6 overflow-auto w-full whitespace-nowrap  [scrollbar-width:none] [&::-webkit-scrollbar]:hidden ']/li[@class=' uppercase   woocommerce-MyAccount-navigation-link woocommerce-MyAccount-navigation-link--edit-account']");

    public static final Target BTN_ACTUALIZAR_INFO = Target.the("botón para actualizar los datos").locatedBy("(//div[@class='lg:block hidden'])[1]");

    public static final Target INP_APELLIDOS = Target.the("input apellidos").locatedBy("//input[contains(@name,'last_name')]");

    public static final Target BTN_GUARDAR = Target.the("botón guardar información")
            .locatedBy("//button[@class='border-2 save-info-btn border-black uppercase py-2 block w-fit px-16 font-semibold text-sm text-center transition-all bg-black text-white']");

    public static final Target TXT_DATO_ACTUALIZADO = Target.the("texto confirmacion de informacion actualizada")
            .locatedBy("//span[normalize-space()='Datos personales actualizados correctamente']");
}
