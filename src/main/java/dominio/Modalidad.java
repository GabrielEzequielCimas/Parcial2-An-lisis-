package dominio;

public class Modalidad {
	String nombre;
	int inversionesAnuales;
	
	public Modalidad(String nombre, int inversionesAnuales) {
		super();
		this.nombre = nombre;
		this.inversionesAnuales = inversionesAnuales;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getInversionesAnuales() {
		return inversionesAnuales;
	}

	public void setInversionesAnuales(int inversionesAnuales) {
		this.inversionesAnuales = inversionesAnuales;
	} 
	
	
}
