package enumerados;

public enum UrlApis {
	
	addPlaceAPI("/maps/api/place/add/json"),
	getPlaceAPI("/maps/api/place/get/json"),
	deletePlaceAPI("/maps/api/place/delete/json"),
	registrarPacienteUsuario("/api_gateway_micec/security/usuario/registrarPacienteUsuario"),
	obtenerPacientePorIdUsuario("/be_micec/paciente/obtenerPacientePorIdUsuario"),
	eliminarPacienteUsuario("/api_gateway_micec/security/usuario/eliminarPacienteUsuario"),
	actualizarPacienteUsuario("/api_gateway_micec/security/usuario/actualizarPacienteUsuario");
	
	private String resource;
	
	UrlApis(String resource)
	{
		this.resource=resource;
	}
	
	public String getResource()
	{
		return resource;
	}
	
}