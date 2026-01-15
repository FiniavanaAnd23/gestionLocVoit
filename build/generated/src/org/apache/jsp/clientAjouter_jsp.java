package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import java.sql.*;

public final class clientAjouter_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("        <title>Ajout Clients</title>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <meta http-equiv=\"X-UA-Compatible\" content=\"IE-edge\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("        <link href=\"css/style.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <!--<link href=\"css/bootstrap.min.css\" rel=\"stylesheet\">-->\n");
      out.write("        <link rel=\"stylesheet\" href=\"css/bootstrap.css\" type=\"text/css\"/>\n");
      out.write("        \n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        \n");
      out.write("        <div class=\"container\">\n");
      out.write("            <center><h1>Ajout Du Client</h1></center>\n");
      out.write("            <hr>\n");
      out.write("            \n");
      out.write("            <form action=\"\" method=\"post\" class=\"form-control\" style=\"position: absolute;left: 30%;width: 500px; height: 570px\">\n");
      out.write("                CIN:\n");
      out.write("                <input type=\"text\" name=\"CIN\" class=\"form-control\" />\n");
      out.write("                Nom:\n");
      out.write("                <input type=\"text\" name=\"NOM\" class=\"form-control\" />\n");
      out.write("                Prénom:\n");
      out.write("                <input type=\"text\" name=\"PRENOM\" class=\"form-control\" />\n");
      out.write("                Email:\n");
      out.write("                <input type=\"email\" name=\"MAIL\" class=\"form-control\" />\n");
      out.write("                Nom d'utilisateur:\n");
      out.write("                <input type=\"text\" name=\"LOGIN\" class=\"form-control\" />\n");
      out.write("                Mot de passe:\n");
      out.write("                <input type=\"password\" name=\"PASSWORD\" class=\"form-control\" />\n");
      out.write("                Adresse:\n");
      out.write("                <input type=\"text\" name=\"ADRESSE\" class=\"form-control\" />\n");
      out.write("                Rôle\n");
      out.write("                <input type=\"text\" name=\"ROLE\" class=\"form-control\" />\n");
      out.write("                \n");
      out.write("                <br/><br/>\n");
      out.write("                <input type=\"submit\" value=\"Enregistrer\" class=\"btn btn-primary btn-lg\" />\n");
      out.write("                <a href=\"client-gestion.jsp\">Annuler</a>\n");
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
        
        String cin;
        String nom, prenom, mail, login, password, adresse, role;
        
        //comment faire pour le variable de type int 
        //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
        cin = request.getParameter("CIN");
        nom = request.getParameter("NOM");
        prenom=request.getParameter("PRENOM");
        mail=request.getParameter("MAIL");
        login=request.getParameter("LOGIN");
        password=request.getParameter("PASSWORD");
        adresse=request.getParameter("ADRESSE");
        role= request.getParameter("ROLE");
        if( cin!=null && nom!=null && prenom!= null && mail!=null && login!=null && password!=null && adresse!=null && role!=null) {
            ps=con.prepareStatement("insert into utilisateur(cin, nom, prenom, mail, login, password, adresse, role)values('"+cin+"','"+nom+"','"+prenom+"','"+mail+"','"+login+"','"+password+"','"+adresse+"','"+role+"')");
            ps.executeUpdate();
            response.sendRedirect("client-gestion.jsp");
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
