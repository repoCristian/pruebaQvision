package com.bonbo.ui.registro;

import net.serenitybdd.screenplay.targets.Target;

public class IngreseInfoUi_02 {
    public static final Target TXT_INGRESA_TU_CUENTA = Target.the("texto ingresa tu cuenta")
            .locatedBy("//h2[normalize-space()='Ingresa a tu cuenta']");

    public static final Target INP_CEDULA = Target.the("input cedula")
            .locatedBy("//input[@id='reg_username']");

    public static final Target INP_NOMBRES = Target.the("input nombres")
            .locatedBy("//input[@id='first_name']");

    public static final Target INP_APELLIDOS = Target.the("input apellidos")
            .locatedBy("//input[@id='last_name']");

    public static final Target INP_CORREO = Target.the("input apellidos")
            .locatedBy("//input[@id='reg_email']");

    public static final Target INP_CONTRASEÑA = Target.the("input contraseña")
            .locatedBy("//input[@id='reg_password']");

    public static final Target INP_CON_CONTRA = Target.the("input confirmar contraseña")
            .locatedBy("//input[@id='reg_password2']");

    public static final Target CHE_AUTORIZO= Target.the("checkbox autorizo")
            .locatedBy("//input[@id='privacy_policy_reg']");
}
