package ejercicio8;

public class Libro
{
	private String titulo;
	private Autor autor;
	private int publicacion;
	private String editorial;
	private int paginas;
	
	public Libro() {
		titulo ="";
		autor = new Autor();
		publicacion = 0;
		editorial = "";
		paginas = 0;
	}
	
	public Libro(String titulo, Autor autor, int publicacion, String editorial, int paginas) {
		this.titulo = titulo;
		this.autor = autor;
		this.publicacion = publicacion;
		this.editorial = editorial;
		this.paginas = paginas;
	}
	
	public String getTitulo() {
		return this.titulo;
	}
	
	public Autor getAutor() {
		return this.autor;
	}
	
	public int getPublicacion() {
		return this.publicacion;
	}
	
	public String getEditorial() {
		return this.editorial;
	}
	
	public int getPaginas() {
		return this.paginas;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public void setAutor(Autor autor) {
		this.autor = autor;
	}
	
	public void setPublicacion(int publicacion) {
		this.publicacion = publicacion;
	}
	
	public void setEditorial(String editorial) {
		this.editorial = editorial;
	}
	
	public void setPaginas(int paginas) {
		this.paginas = paginas;
	}
	

}
