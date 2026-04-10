package com.bonbo.tasks.micuenta;

import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import java.util.List;
import java.util.Map;

import static com.bonbo.ui.micuenta.ActualizarDatosUi.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ActualizarDatos implements Task {

    DataTable data;

    public ActualizarDatos(DataTable data){
        this.data = data;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        List<Map<String,String>> values = data.asMaps(String.class, String.class);

        actor.attemptsTo(
                Click.on(BTN_DATOS),
                Click.on(BTN_ACTUALIZAR_INFO),
                Enter.theValue(values.get(0).get("Apellido")).into(INP_APELLIDOS),
                Click.on(BTN_GUARDAR)
        );
    }

    public static ActualizarDatos nuevaInfo(DataTable data){
        return instrumented(ActualizarDatos.class,data);
    }
}
