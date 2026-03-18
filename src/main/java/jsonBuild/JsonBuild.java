package jsonBuild;

import apiModels.ActualizarPaciente;
import apiModels.RegistrarPaciente;

public class JsonBuild {

	public RegistrarPaciente registrarPacientePayload(String nombre, String apeMaterno, String apePaterno, String email, String password, String telefonoMovil) {
		RegistrarPaciente p = new RegistrarPaciente();
		p.setNombres(nombre);
		p.setApellidoMaterno(apeMaterno);
		p.setApellidoPaterno(apePaterno);
		p.setEmail(email);
		p.setPassword(password);
		p.setTelefonoMovil(telefonoMovil);	
		return p;
	}
	
	public ActualizarPaciente actualizarPacienteEmail(String newEmail) {
		ActualizarPaciente a = new ActualizarPaciente();
		a.setNewEmail(newEmail);
		return a;
	}
	
	
	
}
