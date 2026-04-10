package com.bonbo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.bonbo.ui.bonoregalo.BonoRegaloUi.TXT_CONFIRMACION_BONO;

public class PreguntaBono implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        if (TXT_CONFIRMACION_BONO.isVisibleFor(actor)) {
            return true;
        }
        return false;
    }

    public static Question<Boolean> from() {
        return new PreguntaBono();
    }
}
