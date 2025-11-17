package ejercicio8;

public class TestBiblioteca
{

	public static void main(String[] args)
	{
		Autor autor1 = new Autor("Gabriel", "García Márquez", "Colombiana");
        Autor autor2 = new Autor("Miguel", "de Cervantes", "Española");
        Autor autor3 = new Autor("Jane", "Austen", "Británica");

        Libro libro1 = new Libro("Cien años de soledad", autor1, 1967, "Sudamericana", 471);
        Libro libro2 = new Libro("Don Quijote de la Mancha", autor2, 1605, "Francisco de Robles", 863);
        Libro libro3 = new Libro("Orgullo y prejuicio", autor3, 1813, "T. Egerton", 432);
        
        System.out.println(libro1.getTitulo() + " tiene " + libro1.getPaginas() + " páginas y el nombre y apellidos del autor es " + autor1.getNombre() + " " + autor1.getApellidos());
        System.out.println(libro2.getTitulo() + " tiene " + libro2.getPaginas() + " páginas y el nombre y apellidos del autor es " + autor2.getNombre() + " " + autor2.getApellidos());
        System.out.println(libro3.getTitulo() + " tiene " + libro3.getPaginas() + " páginas y el nombre y apellidos del autor es " + autor3.getNombre() + " " + autor3.getApellidos());
		
	}

}
