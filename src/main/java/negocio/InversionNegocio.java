package negocio;

import dominio.Banco;
import dominio.Modalidad;
import dominio.Inversion;

public class InversionNegocio {
	
	private double capital;
	private double tasas[][];
	private Banco[] bancos;
    private Modalidad[] modos;
	
	
	
	public InversionNegocio(double capital, double[][] tasas) {
		super();
		this.capital = capital;
		this.tasas = tasas;
		//Cargo los bancos
		this.bancos = new Banco[] {
				new Banco("Banco Provincia", tasas[0]),
				new Banco("Banco Nación", tasas[1]),
				new Banco("Banco Hipotecario", tasas[2])
		};
		//cargo las modalidades
		this.modos = new Modalidad[] {
	            new Modalidad("Inversión anual", 1),
	            new Modalidad("Inversión trimestral", 4),
	            new Modalidad("Inversión  mensual", 12)
	    };
	}
	
	public Inversion[] CalcularRendimiento() {
		Inversion[] inversiones = new Inversion[bancos.length * modos.length];
		double capitalFinal= 0;
		int contador = 0;
		for (int i=0; i < bancos.length; i++) {
        	double tasa = bancos[i].getTasaPromedio() / 100;
        	for (int j=0; j < modos.length; j++) {
        		capitalFinal = capital * Math.pow(1 + (tasa / modos[j].getInversionesAnuales()), modos[j].getInversionesAnuales());
        		inversiones[contador] = new Inversion(bancos[i],modos[j],capitalFinal,capitalFinal-capital, tasa);
        		contador ++;
        	}
        }
		return inversiones;
	}
	
	public double[][] getTasas() {
		return tasas;
	}

	public void setTasas(double tasas[][]) {
		this.tasas = tasas;
	}
}
