package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class StepDefinition extends ParentStepDefinition{
	
	public String iniciar_Sesion = "//a[contains(.,'Iniciar sesión')]";
	public String input_Name = "//input[@name='#txt#']";
	public String button_contains = "//button[contains(.,'#txt#')]";
	
	@Given("I am on HomePage")
	public void access_homepage() throws IOException {
		setup();
		System.out.println("On homepage");
	}
	
	@Then("I sign in with email {string} and password {string}") 
	public void sign_in_homepage(String email, String password) throws InterruptedException {
		Thread.sleep(4000);
		if (StepDefinitionBeMicec_Apis.random_email.contains(email)) 
			email = StepDefinitionBeMicec_Apis.random_email;
		System.out.println(email);
		seleniumUtils.click(iniciar_Sesion);
		seleniumUtils.setText(util.replaceText(input_Name, "email"), email);
		seleniumUtils.setText(util.replaceText(input_Name, "password"), password);
		Thread.sleep(2000);
		seleniumUtils.click(util.replaceText(button_contains, "INICIAR SESIÓN"));
	}
	
	@And("I log out from HomePage")
	public void log_out() throws InterruptedException {
		Thread.sleep(10000);
		seleniumUtils.click(util.replaceText(button_contains, "Ver mi cuenta"));
		Thread.sleep(2000);
		seleniumUtils.click(util.replaceText(button_contains, "Cerrar sesión"));
	}
	
	@And("I close the window")
	public void close_window() {
		driver.quit();
	}
	

}
