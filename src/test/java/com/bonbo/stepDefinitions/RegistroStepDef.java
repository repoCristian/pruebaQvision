package com.bonbo.stepDefinitions;

import com.bonbo.questions.PreguntaRegistro_04;
import com.bonbo.tasks.AbrirUrl_00;
import com.bonbo.tasks.registro.ClickRegistrase_03;
import com.bonbo.tasks.registro.IngreseInfoTask_02;
import com.bonbo.tasks.registro.IrOpcionRegistro_01;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;

public class RegistroStepDef {

    @Before
    public void setStage(){
        setTheStage(new OnlineCast());
    }

    @Dado("que el usuario se encuentra en el sitio de bonbonite")
    public void queElUsuarioSeEncuentraEnElSitioDeBonbonite() {
        theActorCalled("User").wasAbleTo(
                AbrirUrl_00.on()
        );
    }

    @Y("se dirige a la opcion registrarse")
    public void seDirigeALaOpcionRegistrarse() {
        theActorInTheSpotlight().attemptsTo(
                IrOpcionRegistro_01.on()
        );
    }
    @Cuando("llena los campos de registro")
    public void llenaLosCamposDeRegistro() {
        theActorInTheSpotlight().attemptsTo(
                IngreseInfoTask_02.on()
        );

    }
    @Cuando("le da click en registrase")
    public void leDaClickEnRegistrase() {
        theActorInTheSpotlight().attemptsTo(
                ClickRegistrase_03.on()
        );
    }
    @Entonces("el usuario debe ver el mensaje")
    public void elUsuarioDebeVerElMensaje() {
        theActorInTheSpotlight().should(
                seeThat(PreguntaRegistro_04.from())
        );
    }




}
