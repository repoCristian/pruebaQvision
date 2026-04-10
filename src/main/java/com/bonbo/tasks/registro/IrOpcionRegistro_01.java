package com.bonbo.tasks.registro;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;


import static com.bonbo.ui.registro.IrOpcionRegistro_01.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;


public class IrOpcionRegistro_01 implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {



        actor.attemptsTo(
                Click.on(BTN_CUENTA),
                Click.on(BTN_REGISTRARSE)
        );
    }

    public static IrOpcionRegistro_01 on(){
        return instrumented(IrOpcionRegistro_01.class);
    }
}
