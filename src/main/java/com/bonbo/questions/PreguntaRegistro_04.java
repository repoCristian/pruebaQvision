package com.bonbo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;


import static com.bonbo.ui.registro.PreguntaRegistroUi_04.TXT_MENSAJE_CONFIRMACION;


public class PreguntaRegistro_04 implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        if (TXT_MENSAJE_CONFIRMACION.isVisibleFor(actor)) {
            return true;
        }
        return false;
    }

    public static Question<Boolean> from() {
        return new PreguntaRegistro_04();
    }

}
