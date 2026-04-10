package com.bonbo.tasks.login;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static com.bonbo.ui.login.RealizarLoginUi.*;
import static com.bonbo.ui.registro.IrOpcionRegistro_01.BTN_CUENTA;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RealizarLogin implements Task {

    private final String cedula;
    private final String contraseña;

    // 1. El constructor recibe los datos
    public RealizarLogin(String cedula, String contraseña) {
        this.cedula = cedula;
        this.contraseña = contraseña;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BTN_CUENTA),
                Enter.theValue(cedula).into(INP_LOGIN_CEDULA),
                Enter.theValue(contraseña).into(INP_LOGIN_CONTRASEÑA),
                Click.on(BTN_INICIAR_SESION)
        );
    }

    public static RealizarLogin on(String cedula,String contraseña){
        return instrumented(RealizarLogin.class,cedula,contraseña);
    }
}
