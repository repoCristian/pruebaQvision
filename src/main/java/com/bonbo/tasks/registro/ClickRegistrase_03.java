package com.bonbo.tasks.registro;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.bonbo.ui.registro.ClickRegistraseUi_03.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ClickRegistrase_03 implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
               Click.on(BTN_REGISTRARSE)
        );
    }

    public static ClickRegistrase_03 on(){
        return instrumented(ClickRegistrase_03.class);
    }
}
