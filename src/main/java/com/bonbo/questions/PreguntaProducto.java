package com.bonbo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.bonbo.ui.producto.MiProductoUi.TXT_PRECIO;

public class PreguntaProducto implements Question<Boolean>{

    @Override
    public Boolean answeredBy(Actor actor) {

        if (TXT_PRECIO .isVisibleFor(actor)) {
            return true;
        }
        return false;
    }

    public static Question<Boolean> from() {
        return new PreguntaProducto();
    }
}
