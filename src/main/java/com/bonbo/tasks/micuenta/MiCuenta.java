package com.bonbo.tasks.micuenta;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.bonbo.ui.micuenta.MiCuentaUi.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;


public class MiCuenta implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(BTN_MENU_ESCRITORIO),
                Click.on(BTN_MI_CUENTA)
        );
    }

    public static MiCuenta on(){
        return instrumented(MiCuenta.class);
    }
}
