package dominio;

public class Banco {
	private String nombre;
	private double[] tasaAnual;
	
	public Banco(String nombre, double[] tasaAnual) {
		super();
		this.nombre = nombre;
		this.tasaAnual = tasaAnual;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double[] getTasaAnual() {
		return tasaAnual;
	}
	public void setTasaAnual(double[] tasaAnual) {
		this.tasaAnual = tasaAnual;
	}
	
	public double getTasaPromedio() {
		double tasa = 0;
		for(int i=0 ; i < tasaAnual.length; i++) {
			tasa += tasaAnual[i];
		}
		return tasa / 3;
	}
	
}
