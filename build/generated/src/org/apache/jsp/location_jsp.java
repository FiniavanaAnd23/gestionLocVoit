package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import java.sql.*;

public final class location_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("        <title>Location</title>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <meta http-equiv=\"X-UA-Compatible\" content=\"IE-edge\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("        \n");
      out.write("        <!--<link href=\"css/bootstrap.min.css\" rel=\"stylesheet\">-->\n");
      out.write("        <link rel=\"stylesheet\" href=\"css/bootstrap.css\" type=\"text/css\"/>\n");
      out.write("        <link rel=\"stylesheet\" href=\"css/style.css\" type=\"text/css\" />\n");
      out.write("        \n");
      out.write("        \n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");
      out.write("\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "headeradmin.jsp", out, false);
      out.write("\n");
      out.write("        ");
      out.write("\n");
      out.write("  \n");
      out.write("        ");
        
        PreparedStatement ps;
        ResultSet rs;
        ps=con.prepareStatement("select * from location");
        rs=ps.executeQuery();
        
      out.write("\n");
      out.write("        \n");
      out.write("        <!--  <br><br/> -->\n");
      out.write("        <div class=\"container\" style=\"width: 100%;margin-top: -20px;padding: 50px;\">\n");
      out.write("            <h1>Liste des locations</h1>\n");
      out.write("\n");
      out.write("            <div style=\"float: right; margin-top: -5%;\" >\n");
      out.write("                <div class=\"\">\n");
      out.write("                    <form name=\"GestionLocationVOITURE\" action=\"/GestionLocationVOITURE/pdflocation\">\n");
      out.write("                        <div class=\"\">\n");
      out.write("                            <div class=\"\">\n");
      out.write("                                <button type=\"submit\" value=\"PDF\" name=\"btnver\" class=\"btn btn-dark btn-lg\">PDF</button>\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("                    </form>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("            <hr>\n");
      out.write("\n");
      out.write("            <form action=\"\" method=\"post\">\n");
      out.write("                <a class=\"btn btn-success btn-lg\" href=\"locationAjouter.jsp\">Ajouter voiture</a>\n");
      out.write("            </form>\n");
      out.write("            <form action=\"\" method=\"post\">                \n");
      out.write("                <div style=\"float: right; margin-top: -4%;left: 66%; width: 350px;\" >\n");
      out.write("                    <div class=\"\">\n");
      out.write("                        <div class=\"\">\n");
      out.write("                            <input type=\"text\" name=\"search\" class=\"form-control\" placeholder=\"Entrer matricule ou l'id d'utilisateur \" autocomplete=\"off\">\n");
      out.write("                            <div class=\"\">\n");
      out.write("                                <button type=\"submit\" value=\"Rechercher\" class=\"btn btn-primary\" style=\"margin-bottom: -2%;float: right; margin-top: -10%\">Rechercher</button>\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("            </form>\n");
      out.write("                <br><br>\n");
      out.write("            \n");
      out.write("            <form action=\"\" method=\"post\">            \n");
      out.write("                <table class=\"table table-bordered\" >\n");
      out.write("                    <tr>\n");
      out.write("                        <th class=\"text-center\">ID</th>\n");
      out.write("                        <th class=\"text-center\">Matricule</th>\n");
      out.write("                        <th class=\"text-center\">Client</th>\n");
      out.write("                        <th class=\"text-center\">NBJ</th>\n");
      out.write("                        <th class=\"text-center\">Prix</th>\n");
      out.write("                        <th class=\"text-center\">Date</th>\n");
      out.write("                        <th class=\"text-center\">Lieu Depart</th>\n");
      out.write("                        <th class=\"text-center\">Lieu Arrivé</th>\n");
      out.write("                        <th class=\"text-center\">Action</th>\n");
      out.write("                    </tr>\n");
      out.write("                    ");

                    //search
                    Statement stat = con.createStatement();
                    String search = request.getParameter("search");
                    String Query;
                    if(search!=null) {
                        Query = "select * from location where matricule like '%"+search+"%' or iduser like '%"+search+"%'";
                    } else {
                        Query = " select * from location order by id desc";
                    }
                    rs = stat.executeQuery(Query);
                    //fin search
                    while(rs.next()){
                    
      out.write("\n");
      out.write("                    <tr>\n");
      out.write("                        <td class=\"text-center\">");
      out.print( rs.getInt("id"));
      out.write("</td>\n");
      out.write("                        <td class=\"text-center\">");
      out.print( rs.getString("matricule"));
      out.write("</td>\n");
      out.write("                        <td class=\"text-center\">");
      out.print( rs.getString("iduser"));
      out.write("</td>\n");
      out.write("                        <td class=\"text-center\">");
      out.print( rs.getString("nbj"));
      out.write("</td>\n");
      out.write("                        <td class=\"text-center\">");
      out.print( rs.getString("prix"));
      out.write("</td>\n");
      out.write("                        <td class=\"text-center\">");
      out.print( rs.getString("date"));
      out.write("</td>\n");
      out.write("                        <td class=\"text-center\">");
      out.print( rs.getString("lieuDepart"));
      out.write("</td>\n");
      out.write("                        <td class=\"text-center\">");
      out.print( rs.getString("lieuArrive"));
      out.write("</td>\n");
      out.write("                        <td class=\"text-center\">\n");
      out.write("                            <a href=\"locationModifier.jsp?id=");
      out.print( rs.getInt("id"));
      out.write("\" class=\"btn btn-warning btn-sm\">Modifier</a>\n");
      out.write("                            <a href=\"locationSupprimer.jsp?id=");
      out.print( rs.getInt("id"));
      out.write("\" class=\"btn btn-danger btn-sm\">Supprimer</a>\n");
      out.write("                        </td>\n");
      out.write("                    </tr>\n");
      out.write("                    ");
 } 
      out.write("\n");
      out.write("                </table>\n");
      out.write("            </form>\n");
      out.write("        </div>      \n");
      out.write("            \n");
      out.write("    ");
      out.write("\n");
      out.write("\n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write("\n");
      out.write("    ");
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
