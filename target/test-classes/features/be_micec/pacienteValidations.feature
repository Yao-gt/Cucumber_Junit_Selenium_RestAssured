      
Feature: Validar creacion de Paciente Usuario

	@Post @Get @Delete @Put
	Scenario Outline: Validar que se haya creado el usuario después de crear a través de api
		Given I am on HomePage
		Given RegistrarPaciente Payload with "<nombre>", "<apeMaterno>", "<apePaterno>", "<email>", "<password>", "<telefonoMovil>"
		When user calls "registrarPacienteUsuario" with "POST" http request
		Then the API call got success with status code 200
		And "estado" in response body is "1"
		And "mensaje" in response body is "Se registro correctamente."
		Then verify id_usuario created maps to "<nombre>" using "obtenerPacientePorIdUsuario"
		Then I sign in with email "<email>" and password "<password>"
		And I log out from HomePage
		Then ActualizarPaciente after being created via api with new email "newEmailTestki@gmail.com"
		When user calls "actualizarPacienteUsuario" with "PUT" http request
		Then I sign in with email "newEmailTestki@gmail.com" and password "<password>"
		And I log out from HomePage
		Then EliminarPaciente after being created via api
		When user calls "eliminarPacienteUsuario" with "DELETE" http request
		Then the API call got success with status code 200
		And "estado" in response body is "1"
		And "mensaje" in response body is "Eliminado correctamente"
		And I close the window
		
		Examples:
			|nombre 	| apeMaterno	|apePaterno 	|email						|password		|telefonoMovil	|
			|Juan			| Torres	 		|Sanchez			|abhjbc@gmail.com	|Axzbs12s		|987654321			|
#			|Pedrito	| Casas	 			|Vargas				|vaCaPed@gmail.com|dsdA5452		|986547123			|
		

			
			
			