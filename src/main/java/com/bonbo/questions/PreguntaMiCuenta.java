package com.bonbo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.bonbo.ui.micuenta.ActualizarDatosUi.TXT_DATO_ACTUALIZADO;

public class PreguntaMiCuenta implements Question<Boolean>{

    @Override
    public Boolean answeredBy(Actor actor) {

        if (TXT_DATO_ACTUALIZADO.isVisibleFor(actor)) {
            return true;
        }
        return false;
    }

    public static Question<Boolean> from() {
        return new PreguntaMiCuenta();
    }

}
