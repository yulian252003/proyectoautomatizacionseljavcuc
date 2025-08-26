package com.cucumber.stepdefinitions;

import com.cucumberpom.base.BaseTest;
import com.cucumberpom.pages.GestionarModuloPimPage;

import io.cucumber.java.en.Then;

public class GestionarModuloPimPageSteps extends BaseTest {

	GestionarModuloPimPage crearPim = new 	GestionarModuloPimPage();
	
	@Then("^El usuario ingresa al modulo PIM$")
	public void elUsuarioIngresaAlModuloPim() throws InterruptedException {
		crearPim.usuarioIngresaAlModuloPim();
	}
	
	@Then("^El usuario hace clic en ingresar empleado$")
	public void elUsuarioHaceClicEnIngresarEmpleado() throws InterruptedException {
		crearPim.usuarioHaceClicEnIngresarEmpleado();
	}
	
	@Then("^El usuario ingresa el nombre completo y el id del empleado$")
	public void elUsuarioIngresaElNombreCompletoYidDelEmpleado() throws InterruptedException {
		crearPim.usuarioIngresaElNombreCompletoYidDelEmpleado();
	}
	
	@Then("^El usuario guarda el formulario con los datos$")
	public void elUsuarioGuardaElFormularioConLosDatos() throws InterruptedException {
		crearPim.usuarioGuardaElFormularioConLosDatos();
	}
	
}
