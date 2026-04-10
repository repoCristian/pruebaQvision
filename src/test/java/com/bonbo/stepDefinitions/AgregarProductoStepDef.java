package com.bonbo.stepDefinitions;

import com.bonbo.questions.PreguntaProducto;
import com.bonbo.tasks.producto.MiProducto;
import com.bonbo.tasks.producto.SeleccionaProducto;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import org.hamcrest.Matchers;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AgregarProductoStepDef {

    @Dado("que el usuario navega por el modulo de zapatos")
    public void queElUsuarioNavegaPorElModuloDeZapatos() {
        theActorCalled("User").wasAbleTo(
                MiProducto.on()
        );
    }

    @Cuando("selecciona producto con su talla para luego añadirlo al carrito")
    public void seleccionaProductoConSuTallaParaLuegoAñadirloAlCarrito() {
        theActorInTheSpotlight().attemptsTo(
                SeleccionaProducto.on()
        );
    }


    @Entonces("el producto debe aparecer en el carrito de compras")
    public void elProductoDebeAparecerEnElCarritoDeCompras() {
        theActorInTheSpotlight().should(
                seeThat(PreguntaProducto.from(), Matchers.equalTo(true))
        );

    }


}
