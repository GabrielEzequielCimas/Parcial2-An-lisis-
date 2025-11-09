package dominio;

import negocio.InversionNegocio;


import java.util.Arrays;
import java.util.Comparator;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/simuladorServlet")
public class simuladorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public simuladorServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //---------------------------Traigo variables del formulario
        double tasas[][] = new double [3][3];
        double capitalInicial = Double.parseDouble(request.getParameter("capital"));
        //provincia
        tasas[0][0] = Double.parseDouble(request.getParameter("prov_a1"));
        tasas[0][1] = Double.parseDouble(request.getParameter("prov_a2"));
        tasas[0][2] = Double.parseDouble(request.getParameter("prov_a3"));
        //nacion
        tasas[1][0] = Double.parseDouble(request.getParameter("nac_a1"));
        tasas[1][1] = Double.parseDouble(request.getParameter("nac_a2"));
        tasas[1][2] = Double.parseDouble(request.getParameter("nac_a3"));
        //hipotecario
        tasas[2][0] = Double.parseDouble(request.getParameter("hip_a1"));
        tasas[2][1] = Double.parseDouble(request.getParameter("hip_a2"));
        tasas[2][2] = Double.parseDouble(request.getParameter("hip_a3"));
        
        InversionNegocio negocio = new InversionNegocio(capitalInicial,tasas);
        Inversion[] inversiones = negocio.CalcularRendimiento();
        //--------------------------Ordeno segun rendimientos
        Arrays.sort(inversiones, Comparator.comparingDouble(Inversion::getCapitalFinal).reversed());
        //--------------------------Selecciono la mejor inversion
        Inversion mejor = inversiones[0];
        
        //envio las variables a la pag resultados
        request.setAttribute("capital", capitalInicial);
        request.setAttribute("inversiones", inversiones);
        request.setAttribute("mejor", mejor);

        request.getRequestDispatcher("resultados.jsp").forward(request, response);
        
	}

}
