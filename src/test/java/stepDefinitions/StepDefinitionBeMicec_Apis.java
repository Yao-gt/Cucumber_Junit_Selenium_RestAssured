package stepDefinitions;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import java.io.IOException;

import enumerados.UrlApis;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;

public class StepDefinitionBeMicec_Apis extends ParentStepDefinition_Apis{
	
	static String id_usuario;
	static String random_email;
	
	@Given("RegistrarPaciente Payload with {string}, {string}, {string}, {string}, {string}, {string}")
	public void registrar_paciente(String nombre, String apeMaterno, String apePaterno, String email, String password, String telefonoMovil) throws IOException {
		random_email = String.valueOf((int) (Math.random()*(10000-1))+1)+email;
		System.out.println(random_email);
		res = given().spec(util.requestSpecification()).body(data.registrarPacientePayload(nombre, apeMaterno, apePaterno, random_email, password, telefonoMovil));
	}
	
	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String method) {
		UrlApis resourceAPI=UrlApis.valueOf(resource);
		System.out.println(resourceAPI.getResource());
		
		resspec =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
			
		if(method.equalsIgnoreCase("POST")) {
			response =res.when().post(resourceAPI.getResource());
			id_usuario = util.getJsonPath(response,"token.idUsuario");
			System.out.println("POST id_usuario: " + id_usuario);
			System.out.println("Response POST: "+response.getBody().asString());
		}
		else if(method.equalsIgnoreCase("GET")) {
			response =res.when().get(resourceAPI.getResource());
			id_usuario = util.getJsonPath(response,"paciente.usuario");
			System.out.println("GET id_usuario: " + id_usuario);
			System.out.println("Response GET: "+response.getBody().asString());
		}
		else if(method.equalsIgnoreCase("DELETE")) {
			response =res.when().delete(resourceAPI.getResource());
			System.out.println("Response DELETE: "+response.getBody().asString());
		}
		else if(method.equalsIgnoreCase("PUT")) {
			response =res.when().put(resourceAPI.getResource());
			System.out.println("Response PUT: "+response.getBody().asString());
		}
		
		
	}
	
	@Then("the API call got success with status code {int}")
	public void the_API_call_got_success_with_status_code(Integer int1) {
		assertEquals(response.getStatusCode(),200);	
	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String Expectedvalue) {
		assertEquals(util.getJsonPath(response,keyValue),Expectedvalue);
	}
	
	@Then("verify id_usuario created maps to {string} using {string}")
	public void verify_Id_usuario_created_maps_to_using(String expectedName, String resource) throws IOException {
		System.out.println("Verifying");
		res=given().urlEncodingEnabled(false).spec(util.requestSpecification()).queryParam("idUsuario",id_usuario);
		user_calls_with_http_request(resource,"GET");
		String actualName = util.getJsonPath(response,"paciente.nombres");
		System.out.println("Actual name: " + actualName + "\nExpected name: " + expectedName);
		assertEquals(actualName,expectedName);
	}
	
	@Then("EliminarPaciente after being created via api")
	public void delete_user_after_being_created() throws IOException {
		if (id_usuario.isEmpty()) {
			registrar_paciente("Jose","Jose","Jose","testcreated@gmail.com","123456789Az","988547123");
			user_calls_with_http_request("registrarPacienteUsuario","POST");
		}
		System.out.println("codUsuario to eliminate: " + id_usuario);
		res = given().spec(util.requestSpecification()).header("codUsuario", id_usuario);
	}
	
	@Then("ActualizarPaciente after being created via api with new email {string}")
	public void update_user_after_being_created(String newEmail) throws IOException {
		if (id_usuario.isEmpty()) {
			registrar_paciente("Jose","Jose","Jose","testcreated@gmail.com","123456789Az","988547123");
			user_calls_with_http_request("registrarPacienteUsuario","POST");
		}
		System.out.println("codUsuario to update: " + id_usuario);
		res = given().spec(util.requestSpecification()).header("codUsuario", id_usuario).body(data.actualizarPacienteEmail(newEmail));
	}
	
	
}
