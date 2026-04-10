package com.bonbo.tasks.producto;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.bonbo.ui.producto.MiProductoUi.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SeleccionaProducto implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(BTN_TALLA, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(BTN_TALLA),
                Click.on(BTN_COMPRAR_AHORA)
        );
    }

    public static SeleccionaProducto on(){
        return instrumented(SeleccionaProducto.class);
    }

}
