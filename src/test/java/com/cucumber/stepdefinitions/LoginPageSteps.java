package com.cucumber.stepdefinitions;

import com.cucumberpom.base.BaseTest;
import com.cucumberpom.pages.LoginPage;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginPageSteps extends BaseTest {

	@Before
	public void openBrowser(){
		BaseTest.initBrowser();
	}
	
	@After
	public void tearDown() throws InterruptedException{
		Thread.sleep(8000);
		driver.close();
	}
	
	LoginPage loginPage;
	
	@Given("^Que el usuario esta en el Home Page$")
	public void queElUsuarioEstaEnElHomePage() {
		String url = prop.getProperty("applicationUrl");
		driver.get(url);
		loginPage = new LoginPage();
	}
	
	@Then("^Verificar que el usuario este en el Home Page$")
	public void verificarQueElUsuarioEsteEnElHomePage() throws InterruptedException {
	     
		loginPage.sistemaVerificaQueElUsuarioEsteEnElHomePage();
	}
	
	@Then("^El usuario ingresa las credenciales$")
	public void elUsuarioIngresaLasCredenciales() throws InterruptedException {
	     
		loginPage.usuarioIngresaLasCredenciales();
	}
}
