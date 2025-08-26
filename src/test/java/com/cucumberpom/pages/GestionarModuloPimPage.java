package com.cucumberpom.pages;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.cucumberpom.base.BaseTest;
import com.cucumberpom.utils.MetodosGenerales;

public class GestionarModuloPimPage extends BaseTest {
	

	@FindBy(linkText = "Add Employee")
	WebElement adicionarEmpleado;
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	
	public GestionarModuloPimPage() {
		PageFactory.initElements(driver, this);
	}

	public void usuarioIngresaAlModuloPim() throws InterruptedException{
		try {
			WebElement pim = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']")));
			pim.click();
		}catch (Exception e) {
			System.out.println("Opciono no disponible");
		}
	}
	
	public void usuarioHaceClicEnIngresarEmpleado() throws InterruptedException{
		try {
			WebElement empleado = wait.until(ExpectedConditions.elementToBeClickable(adicionarEmpleado));
			empleado.click();
		}catch (Exception e) {
			System.out.println("Opciono no disponible");
		}
	}
	
	public void usuarioIngresaElNombreCompletoYidDelEmpleado() {
		Map<String, String> datos = MetodosGenerales.obtenerRegistroDisponibleYMarcarUsado("src/test/resources/datos.xlsx");
		
		String primerNombre = datos.get("Primer Nombre");
		String SegundoNombre = datos.get("Segundo Nombre");
		String apellido = datos.get("Apellido");
		String otroId = datos.get("Cedula");
		String numeroLicenciaConduccion = datos.get("Licencia de conduccion");
		String fechaExpiracionLicencia = datos.get("Fecha expiracion Licencia");
		String fechaDeNacimiento = datos.get("Fecha de Nacimiento");
		String genero = datos.get("Genero");
		String numeroNacionalidad = datos.get("Numeronacionalidad");
		int numeroNacionalidadInt = Integer.parseInt(numeroNacionalidad);
		String numeroEstadoCivil = datos.get("Numero estado civil");
		int numeroEstadoCivilInt = Integer.parseInt(numeroEstadoCivil);
		
		
		//System.out.println("OJJJJJOOOOOOOOOOJOOOOOOOOOOOOOOOOOO" + primerNombre);
	
		try {
			WebElement campoNombrePrimerNombre = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
			WebElement campoNombreSegundoNombre = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("middleName")));
			WebElement campoApellido = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastName")));
			
			campoNombrePrimerNombre.sendKeys(primerNombre);
			campoNombreSegundoNombre.sendKeys(SegundoNombre);
			campoApellido.sendKeys(apellido);
			
			WebElement guardar1 = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[class=\"oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space\"]")));
			guardar1.click();
			
			Thread.sleep(7000);
			WebElement campoOtroId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Other Id\"]/following::input[1]")));
			WebElement campoNumeroLicenciaConduccion = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Driver's License Number\"]/following::input[1]")));
			WebElement campoFechaExpiracionLicencia = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"License Expiry Date\"]/following::input[1]")));
			
			campoOtroId.sendKeys(otroId);
			campoNumeroLicenciaConduccion.sendKeys(numeroLicenciaConduccion);
			campoFechaExpiracionLicencia.sendKeys(fechaExpiracionLicencia);
			
			//Thread.sleep(5000);
			WebElement nacionalidad = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[1]")));
			nacionalidad.click();
			
			MetodosGenerales.recorrerCombos(driver, numeroNacionalidadInt);
			
			WebElement estadoMarital = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[1]")));
			estadoMarital.click();
			
			MetodosGenerales.recorrerCombos(driver, numeroEstadoCivilInt);
			
			WebElement campoFechaDeNacimiento = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Date of Birth\"]/following::input[1]")));
			
			campoFechaDeNacimiento.sendKeys(fechaDeNacimiento);
			
			//Valida género
			if(genero.equalsIgnoreCase("Hombre")) {
				WebElement genderPerson = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class='oxd-radio-input oxd-radio-input--active --label-right oxd-radio-input'])[1]")));
				genderPerson.click();
			}
			else if (genero.equalsIgnoreCase("Mujer")) {
				WebElement genderPerson = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[@class='oxd-radio-input oxd-radio-input--active --label-right oxd-radio-input'])[2]")));
				genderPerson.click();
			}
			
			
		} catch (Exception e) {
			System.out.println("Error al ingresar el dato" + e.getMessage());
		}
	}
	
	
	public void usuarioGuardaElFormularioConLosDatos() throws InterruptedException{
		try {
			WebElement guardar = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space'])[1]")));
			guardar.click();
			Thread.sleep(5000);
			
			MetodosGenerales.marcarPrimerDisponibleComoUsado("src/test/resources/datos.xlsx");
			
		}catch (Exception e) {
			System.out.println("Opciono no disponible");
		}
	}
	
	
}
