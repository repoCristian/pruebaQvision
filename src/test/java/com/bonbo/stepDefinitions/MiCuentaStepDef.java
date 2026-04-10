package com.bonbo.stepDefinitions;

import com.bonbo.questions.PreguntaMiCuenta;
import com.bonbo.tasks.micuenta.ActualizarDatos;
import com.bonbo.tasks.micuenta.MiCuenta;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import org.hamcrest.Matchers;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class MiCuentaStepDef {


        @Dado("que el usuario se dirige a los datos de su cuenta")
        public void queElUsuarioSeDirigeALosDatosDeSuCuenta() {
            theActorCalled("User").wasAbleTo(
                    MiCuenta.on()
            );
        }

        @Cuando("el usuario actualiza su apellido")
        public void elUsuarioActualizaSuApellido(DataTable data) {
            theActorInTheSpotlight().attemptsTo(
                    ActualizarDatos.nuevaInfo(data)
            );
        }

        @Entonces("se deben mostrar el mensaje Datos personales actualizados correctamente")
        public void verificarMensajeActualizacion() {
            theActorInTheSpotlight().should(
                    seeThat(PreguntaMiCuenta.from(), Matchers.equalTo(true))
            );

         }

}
