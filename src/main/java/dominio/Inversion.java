package dominio;

public class Inversion {

	private Banco banco;
	private Modalidad modalidad;
	private double capitalFinal;
	private double rendimiento;
	private double tasaPromedio;
	
	public Inversion(Banco banco, Modalidad modalidad, double capitalFinal, double rendimiento, double tasaPromedio) {
		super();
		this.banco = banco;
		this.modalidad = modalidad;
		this.capitalFinal = capitalFinal;
		this.rendimiento = rendimiento;
		this.tasaPromedio = tasaPromedio;
	}
	public Banco getBanco() {
		return banco;
	}
	public void setBanco(Banco banco) {
		this.banco = banco;
	}
	public Modalidad getModalidad() {
		return modalidad;
	}
	public void setModalidad(Modalidad modalidad) {
		this.modalidad = modalidad;
	}
	public double getCapitalFinal() {
		return capitalFinal;
	}
	public void setCapitalFinal(double capitalFinal) {
		this.capitalFinal = capitalFinal;
	}
	public double getRendimiento() {
		return rendimiento;
	}
	public void setRendimiento(double rendimiento) {
		this.rendimiento = rendimiento;
	}
	public double tasaPromedio() {
		return tasaPromedio;
	}
	public void setTasaPromedio(double tasaPromedio) {
		this.tasaPromedio = tasaPromedio;
	}
	
	
}
