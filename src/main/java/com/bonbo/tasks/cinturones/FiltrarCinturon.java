package com.bonbo.tasks.cinturones;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.bonbo.ui.cinturones.CinturonesUi.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class FiltrarCinturon implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(BTN_FILTRO),
                Click.on(CHE_PRECIO),
                Click.on(BTN_FILTRAR)
        );
    }

    public static FiltrarCinturon on(){
        return instrumented(FiltrarCinturon.class);
    }

}
