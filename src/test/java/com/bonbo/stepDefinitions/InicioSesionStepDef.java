package com.bonbo.stepDefinitions;

import com.bonbo.questions.PreguntaRegistro_04;

import com.bonbo.tasks.login.RealizarLogin;

import io.cucumber.java.es.Cuando;

import io.cucumber.java.es.Entonces;

import org.hamcrest.Matchers;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;

public class InicioSesionStepDef {

    @Cuando("se dirige a cuenta he ingresa la cedula {string} y la contraseña {string}")
    public void realizarLogin(String cedula, String contraseña) {
        theActorInTheSpotlight().attemptsTo(
                RealizarLogin.on(cedula, contraseña)
        );
    }

    @Entonces("debería ver el mensaje de bienvenida")
    public void deberíaVerElMensajeDeBienvenida() {
        theActorInTheSpotlight().should(
                seeThat(
                        PreguntaRegistro_04.from(), Matchers.equalTo(true)
                )
        );
    }
}
