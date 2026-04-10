package com.bonbo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.bonbo.ui.cinturones.CinturonesUi.TXT_NO_PRODUCTOS;

public class PreguntaCinturon implements Question<Boolean>{

    @Override
    public Boolean answeredBy(Actor actor) {

        if (TXT_NO_PRODUCTOS.isVisibleFor(actor)) {
            return true;
        }
        return false;
    }

    public static Question<Boolean> from() {
        return new PreguntaCinturon();
    }
}
