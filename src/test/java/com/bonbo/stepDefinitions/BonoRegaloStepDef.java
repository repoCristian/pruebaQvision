package com.bonbo.stepDefinitions;

import com.bonbo.questions.PreguntaBono;
import com.bonbo.tasks.bonoregalo.BonoRegalo;
import com.bonbo.tasks.bonoregalo.ValorBono;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import org.hamcrest.Matchers;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class BonoRegaloStepDef {


    @Dado("que el cliente ingresa al módulo de Bonos de regalo")
    public void queElClienteIngresaAlMóduloDeBonosDeRegalo() {
        theActorCalled("User").wasAbleTo(
                BonoRegalo.on()
        );
    }

    @Cuando("elige el valor del bono para añadirlo al carrito")
    public void eligeElValorDelBonoParaAñadirloAlCarrito() {
        theActorInTheSpotlight().attemptsTo(
                ValorBono.on()
        );
    }

    @Entonces("debe aparecer el mensaje bono de regalo en el carrito")
    public void debeAparecerElMensajeBonoDeRegaloEnElCarrito() {
        theActorInTheSpotlight().should(
                seeThat(PreguntaBono.from(), Matchers.equalTo(true)));
    }
}
