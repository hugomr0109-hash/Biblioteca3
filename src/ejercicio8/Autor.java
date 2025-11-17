package ejercicio8;

public class Autor
{
	private String nombre;
	private String apellidos;
	private String nacionalidad;
	
	
	public Autor() {
		nombre = "";
		apellidos = "";
		nacionalidad="";
	}
	
	public Autor(String nombre, String apellidos, String nacionalidad) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.nacionalidad = nacionalidad;
	}
	
	public String getNombre() {
		return this.nombre;
	}
	
	public String getApellidos() {
		return this.apellidos;
	}
	
	public String getNacionalidad() {
		return this.nacionalidad;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	
	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}
	

}
