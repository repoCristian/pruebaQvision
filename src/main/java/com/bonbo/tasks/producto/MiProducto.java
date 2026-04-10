package com.bonbo.tasks.producto;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;



import static com.bonbo.ui.producto.MiProductoUi.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class MiProducto implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(BTN_ZAPATOS),
                Click.on(TIPO_ZAPATO)

        );
    }

    public static MiProducto on(){
        return instrumented(MiProducto.class);
    }
}
