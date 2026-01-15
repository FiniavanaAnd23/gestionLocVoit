package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import java.sql.*;

public final class voitureAjouter_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  static {
    _jspx_dependants = new java.util.ArrayList<String>(1);
    _jspx_dependants.add("/connectBD.jsp");
  }

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");

    //connection a la bd
        Connection con;
        String url="jdbc:mysql://localhost:3306/gestionLocationVoiture?zeroDateTimeBehavior=convertToNull";
        String Driver="com.mysql.jdbc.Driver";
        String user="root";
        String clave="password";
        
        Class.forName(Driver);
        con = DriverManager.getConnection(url,user,clave);
        

      out.write('\n');
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>Ajout de Voiture</title>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <meta http-equiv=\"X-UA-Compatible\" content=\"IE-edge\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("        \n");
      out.write("        <!--<link href=\"css/bootstrap.min.css\" rel=\"stylesheet\">-->\n");
      out.write("        <link rel=\"stylesheet\" href=\"css/bootstrap.css\" type=\"text/css\"/>\n");
      out.write("        <link rel=\"stylesheet\" href=\"css/style.css\" type=\"text/css\" />\n");
      out.write("        \n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        \n");
      out.write("        <div class=\"container\">\n");
      out.write("            <center><h1>Ajout De Voiture</h1></center>\n");
      out.write("            <hr>\n");
      out.write("            <form action=\"\" method=\"post\" class=\"form-control\" style=\"position: absolute; left: 30%;width: 500px; height: 535px\">\n");
      out.write("                Voiture:\n");
      out.write("                <input type=\"text\" name=\"MATRICULE\" class=\"form-control\" autocomplete=\"off\" value=\"CL\"/>\n");
      out.write("                Marque:\n");
      out.write("                <input type=\"text\" name=\"MARQUE\" class=\"form-control\" autocomplete=\"off\"/>\n");
      out.write("                Modèle:\n");
      out.write("                <input type=\"text\" name=\"MODELE\" class=\"form-control\" autocomplete=\"off\"/>\n");
      out.write("                Kilomètrage:\n");
      out.write("                <input type=\"text\" name=\"KM\" class=\"form-control\" autocomplete=\"off\"/>\n");
      out.write("                Année:\n");
      out.write("                <input type=\"date\" name=\"ANNEE\" class=\"form-control\" autocomplete=\"off\"/>\n");
      out.write("                Carburant:\n");
      out.write("                <input type=\"text\" name=\"CARBURANT\" class=\"form-control\" autocomplete=\"off\" />\n");
      out.write("                Prix:\n");
      out.write("                <input type=\"text\" name=\"PRIX\" class=\"form-control\" autocomplete=\"off\" />\n");
      out.write("                \n");
      out.write("                <br/><br/>\n");
      out.write("                <input type=\"submit\" value=\"Enregistrer\" class=\"btn btn-primary btn-lg\" />\n");
      out.write("                <a href=\"voiture-gestion.jsp\">Annuler</a>\n");
      out.write("                \n");
      out.write("            </form>\n");
      out.write("        \n");
      out.write("        \n");
      out.write("    \n");
      out.write("        </div>\n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write("\n");

        PreparedStatement ps;
        
        
        // comment faire pour enregistrer une variable de type int
        //variable qui doit être int 
        String matricule, km, prix;
        //variable string
        String marque, modele, annee, carburant;
        
        //comment faire pour le variable de type int 
        //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
        matricule = request.getParameter("MATRICULE");
        marque = request.getParameter("MARQUE");
        modele = request.getParameter("MODELE");
        km = request.getParameter("KM");
        annee =request.getParameter("ANNEE");
        carburant =request.getParameter("CARBURANT");
        prix =request.getParameter("PRIX");
       try {
        if( matricule!=null && marque!=null && modele!= null && km!=null && annee!=null && carburant!=null && prix!=null) {
            ps=con.prepareStatement("insert into voiture(matricule, marque, modele, km, annee, carburant, prix)values('"+matricule+"','"+marque+"','"+modele+"','"+km+"','"+annee+"','"+carburant+"','"+prix+"')");
            ps.executeUpdate();
            response.sendRedirect("voiture-gestion.jsp");
        }
        } catch(Exception e) {
        out.println("<p style='position:relative;float:right;right:50px;margin-top:8%;color:red'>ERREUR DANS UN CHAMP OU CHAMP VIDE!</p>");                
        }

    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
