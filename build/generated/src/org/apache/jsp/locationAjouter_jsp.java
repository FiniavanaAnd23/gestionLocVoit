package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class locationAjouter_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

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
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>Ajout Clients</title>\n");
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
      out.write("            <h1>Ajouter Client</h1>\n");
      out.write("            <hr>\n");
      out.write("            <form action=\"\" method=\"post\" class=\"form-control\" style=\"width: 500px; height: 500px\">\n");
      out.write("                Id :\n");
      out.write("                <input type=\"text\" readonly=\"readonly\" class=\"form-control\" />\n");
      out.write("                Matricule :\n");
      out.write("                <input type=\"text\" name=\"txtMatricule\" class=\"form-control\" />\n");
      out.write("                Client :\n");
      out.write("                <input type=\"text\" name=\"txtIduser\" class=\"form-control\" />\n");
      out.write("                Nombre de jours :\n");
      out.write("                <input type=\"text\" name=\"txtNbj\" class=\"form-control\" />\n");
      out.write("                Prix :\n");
      out.write("                <input type=\"text\" name=\"txtPrix\" class=\"form-control\" />\n");
      out.write("                Date :\n");
      out.write("                <input type=\"date\" name=\"txtDate\" class=\"form-control\" />\n");
      out.write("                Lieu De Depart :\n");
      out.write("                <input type=\"text\" name=\"txtLieuDepart\" class=\"form-control\" />\n");
      out.write("                Lieu D'Arrivé :\n");
      out.write("                <input type=\"text\" name=\"txtLieuArrive\" class=\"form-control\" />\n");
      out.write("                \n");
      out.write("                <br/><br/>\n");
      out.write("                <input type=\"submit\" value=\"Enregistrer\" class=\"btn btn-primary btn-lg\" />\n");
      out.write("                <a href=\"gestion-clients.jsp\">Annuler</a>\n");
      out.write("                \n");
      out.write("            </form>\n");
      out.write("        \n");
      out.write("        \n");
      out.write("    \n");
      out.write("        </div>\n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write("\n");

    //connection a la bd
        Connection con;
        String url="jdbc:mysql://localhost:3306/gestionLocationVoiture?zeroDateTimeBehavior=convertToNull";
        String Driver="com.mysql.jdbc.Driver";
        String user="root";
        String clave="password";
        
        Class.forName(Driver);
        con = DriverManager.getConnection(url,user,clave);
        
        PreparedStatement ps;
        
        String matricule, iduser, nbj, prix;
        String date, lieuDepart, lieuArrive;
        
        //comment faire pour le variable de type int 
        //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
        matricule = request.getParameter("txtMatricule");
        iduser=request.getParameter("txtIduser");
        nbj=request.getParameter("txtNbj");
        prix=request.getParameter("txtPrix");
        date=request.getParameter("txtDate");
        lieuDepart=request.getParameter("txtLieuDepart");
        lieuArrive= request.getParameter("txtLieuArrive");
        if( matricule!=null && iduser!= null && nbj!=null && prix!=null && date!=null && lieuDepart!=null && lieuArrive!=null) {
            ps=con.prepareStatement("insert into location(matricule, iduser, nbj, prix, date, lieu-depart, lieu-arrive)values('"+matricule+"','"+iduser+"','"+nbj+"','"+prix+"','"+date+"','"+lieuDepart+"','"+lieuArrive+"')");
            ps.executeUpdate();
            response.sendRedirect("gestion-clients.jsp");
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
