package com.bonbo.tasks.bonoregalo;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.bonbo.ui.bonoregalo.BonoRegaloUi.*;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class BonoRegalo implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(BTN_MENU),
                Click.on(BTN_BONOS_REGALO)
        );
    }

    public static BonoRegalo on(){
        return instrumented(BonoRegalo.class);
    }

}
