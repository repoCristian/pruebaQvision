package com.bonbo.tasks.cinturones;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.bonbo.ui.cinturones.CinturonesUi.*;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class Cinturones implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(BTN_CINTURONES)
        );
    }

    public static Cinturones on(){
        return instrumented(Cinturones.class);
    }

}
