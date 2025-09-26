
package servletPack;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class calculadora extends HttpServlet {




    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        double op1 = 0;
        double op2 = 0;
        double res = 0;
        try{
            op1 = Double.parseDouble(request.getParameter("operador1"));
            op2 = Double.parseDouble(request.getParameter("operador2"));
        }catch (Exception e){
        response.setContentType("text/html");
        
        PrintWriter out=response.getWriter();
        
        out.println("<html>");
        out.println("<head><title>FormularioServlet</title></head>");
        out.println("<body>");
        out.println("<p>Datos incorrectos</p>");
        out.println("<a href=\"index.html\">Volver</a>");
        out.println("</body>");
        out.println("</html>");
        }
        
        response.setContentType("text/html");        
        PrintWriter out=response.getWriter();
        
        if(request.getParameter("operacion").equalsIgnoreCase("suma") ){
            res = op1 + op2;
        out.println("<html>");
        out.println("<head><title>FormularioServlet</title></head>");
        out.println("<body>");
        out.println("<p>Resultado de la suma</p>");
        out.println("<p>"+res+"</p>");
        out.println("</body>");
        out.println("</html>");
        }
        
        if(request.getParameter("operacion").equalsIgnoreCase("resta") ){
            res = op1 - op2;
        out.println("<html>");
        out.println("<head><title>FormularioServlet</title></head>");
        out.println("<body>");
        out.println("<p>Resultado de la resta</p>");
        out.println("<p>"+res+"</p>");
        out.println("</body>");
        out.println("</html>");
        }
        
        if(request.getParameter("operacion").equalsIgnoreCase("multiplicacion") ){
            res = op1 * op2;
        out.println("<html>");
        out.println("<head><title>FormularioServlet</title></head>");
        out.println("<body>");
        out.println("<p>Resultado de la multiplicacion</p>");
        out.println("<p>"+res+"</p>");
        out.println("</body>");
        out.println("</html>");
        }
        
        if(request.getParameter("operacion").equalsIgnoreCase("division") ){
            res = op1 / op2;
        out.println("<html>");
        out.println("<head><title>FormularioServlet</title></head>");
        out.println("<body>");
        out.println("<p>Resultado de la division</p>");
        out.println("<p>"+res+"</p>");
        out.println("</body>");
        out.println("</html>");
        }
        
    }


    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
