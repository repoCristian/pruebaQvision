package com.bonbo.tasks.bonoregalo;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.bonbo.ui.bonoregalo.BonoRegaloUi.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ValorBono implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(BTN_VALOR),
                Click.on(BTN_COMPRAR)
        );
    }

    public static ValorBono on(){
        return instrumented(ValorBono.class);
    }
}
