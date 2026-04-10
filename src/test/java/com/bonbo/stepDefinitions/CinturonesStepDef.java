package com.bonbo.stepDefinitions;

import com.bonbo.questions.PreguntaCinturon;

import com.bonbo.tasks.cinturones.Cinturones;
import com.bonbo.tasks.cinturones.FiltrarCinturon;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import org.hamcrest.Matchers;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CinturonesStepDef {

    @Dado("que el usuario se dirige a la sección Cinturones")
    public void queElUsuarioSeDirigeALaSecciónCinturones() {
        theActorCalled("User").wasAbleTo(
                Cinturones.on()
        );
    }

    @Cuando("filtra por precio menor a cincuenta mil")
    public void filtraPorPrecioMenorACincuentaMil() {
        theActorInTheSpotlight().attemptsTo(
                FiltrarCinturon.on()
        );
    }


    @Entonces("el sistema debe mostrar que No se han encontrado productos que coincidan con tu selección")
    public void elSistemaDebeMostrarQueNoSeHanEncontradoProductosQueCoincidanConTuSelección() {
        theActorInTheSpotlight().should(
                seeThat(PreguntaCinturon.from(), Matchers.equalTo(true)));
    }

}
