package com.bonbo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AbrirUrl_00 implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url("https://www.bon-bonite.com/")
        );
    }

    public static AbrirUrl_00 on(){
        return instrumented(AbrirUrl_00.class);
    }
}
