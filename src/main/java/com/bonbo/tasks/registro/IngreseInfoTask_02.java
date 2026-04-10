package com.bonbo.tasks.registro;

import com.github.javafaker.Faker;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.Random;

import static com.bonbo.ui.registro.IngreseInfoUi_02.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IngreseInfoTask_02 implements Task {



    @Override
    public <T extends Actor> void performAs(T actor) {

        int numeroAleatorio = new Random().nextInt(900000) + 100000;

        Faker faker = new Faker();
        String nombreAleatorio = faker.name().firstName();
        String apellidoAleatorio = faker.name().lastName();
        String emailAleatorio = faker.internet().emailAddress();
        String claveAleatoria = RandomStringUtils.randomAlphanumeric(10);
        String textoLargo = faker.lorem().sentence(5);

        actor.attemptsTo(
                Enter.theValue(String.valueOf(numeroAleatorio)).into(INP_CEDULA),
                Enter.theValue(nombreAleatorio).into(INP_NOMBRES),
                Enter.theValue(apellidoAleatorio).into(INP_APELLIDOS),
                Enter.theValue(emailAleatorio).into(INP_CORREO),
                Enter.theValue(claveAleatoria).into(INP_CONTRASEÑA),
                Enter.theValue(claveAleatoria).into(INP_CON_CONTRA),
                Click.on(CHE_AUTORIZO)
        );
    }

    public static IngreseInfoTask_02 on(){
        return instrumented(IngreseInfoTask_02.class);
    }
}