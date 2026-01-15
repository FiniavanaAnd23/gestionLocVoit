package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class gestion_002dclients_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>Gestion Clients</title>\n");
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
      out.write("        <ul>\n");
      out.write("            <li><a href=\"#contact\">Contact</a></li>\n");
      out.write("            <li><a href=\"#contact\">Location</a></li>\n");
      out.write("            <li><a href=\"#equipe\">Gestion Voitures</a></li>\n");
      out.write("            <li class=\"location\">\n");
      out.write("                <a href=\"javascript:void(0)\" class=\"locationbtn\">Gestion Clients</a>\n");
      out.write("                <div class=\"location-content\">\n");
      out.write("                    <a href='#'>Véhicules léger</a>\n");
      out.write("                    <a href='#'>Véhicules lourd</a>\n");
      out.write("                    <a href='#'>Voitures de luxe</a>\n");
      out.write("                </div>\n");
      out.write("            </li>\n");
      out.write("            <li><a class=\"\" href=\"#accueil\">Accueil</a></li>\n");
      out.write("            \n");
      out.write("        </ul>   \n");
      out.write("        \n");
      out.write("            <img class=\"fakeimg\" src=\"img/4.jpg\" style=\"height:300px;\">\n");
      out.write("        \n");
      out.write("            <div class=\"card1\">\n");
      out.write("                    <div class=\"\">\n");
      out.write("                        <center>\n");
      out.write("                        <h2>Gestion des Clients</h2>\n");
      out.write("                    \n");
      out.write("                        <p style=\"font-size: 18px;\">\n");
      out.write("                           Interface pour administrateur\n");
      out.write("                        </p>\n");
      out.write("                        </center>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("            <hr/>\n");
      out.write("            \n");
      out.write("           \n");
      out.write("        \n");
      out.write("        \n");
      out.write("        \n");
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
        ResultSet rs;
        ps=con.prepareStatement("select * from utilisateur");
        rs=ps.executeQuery(); 
    
    
      out.write("\n");
      out.write("    \n");
      out.write("    <br><br/>\n");
      out.write("    \n");
      out.write("    <div class=\"container\" style=\"width: 100%;margin-top: -20px;padding: 50px;\n");
      out.write("\">\n");
      out.write("        <h1>Liste des Clients</h1>\n");
      out.write("        <hr>\n");
      out.write("        \n");
      out.write("        <a style=\"position: relative;\" class=\"btn btn-success btn-lg\" href=\"clientAjouter.jsp\">Ajouter des clients</a>\n");
      out.write("        <div style=\"position: relative; margin-top: -3%;left: 70%\" >\n");
      out.write("            <form action=\"\" method=\"get\">\n");
      out.write("                <input type=\"text\" class=\"form-control\" name=\"q\" placeholder=\"Rechercher par ici..\" style=\"width:300px\" />\n");
      out.write("            </form>\n");
      out.write("        </div>\n");
      out.write("        \n");
      out.write("        <br><br>\n");
      out.write("        \n");
      out.write("        <table class=\"table table-bordered\" >\n");
      out.write("            <tr>\n");
      out.write("                <th class=\"text-center\">CIN</th>\n");
      out.write("                <th class=\"text-center\">Nom</th>\n");
      out.write("                <th class=\"text-center\">Prenom</th>\n");
      out.write("                <th class=\"text-center\">Email</th>\n");
      out.write("                <th class=\"text-center\">Login</th>\n");
      out.write("                <th class=\"text-center\">Mot de passe</th>\n");
      out.write("                <th class=\"text-center\">Adresse</th>\n");
      out.write("                <th class=\"text-center\">Rôle</th>\n");
      out.write("                <th class=\"text-center\">Action</th>\n");
      out.write("            </tr>\n");
      out.write("            ");
      out.write("\n");
      out.write("            \n");
      out.write("            ");

       
                while(rs.next()){
            
      out.write("\n");
      out.write("            \n");
      out.write("            \n");
      out.write("            <tr>\n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getInt("iduser"));
      out.write("</td>            \n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getString("nom"));
      out.write("</td>\n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getString("prenom"));
      out.write("</td>\n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getString("mail"));
      out.write("</td>\n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getString("login"));
      out.write("</td>\n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getString("password"));
      out.write("</td>\n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getString("adresse"));
      out.write("</td>\n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getString("role"));
      out.write("</td>\n");
      out.write("                <td class=\"text-center\">\n");
      out.write("                    <a href=\"clientModifier.jsp?id=");
      out.print( rs.getInt("iduser"));
      out.write("\" class=\"btn btn-warning btn-sm\">Modifier</a>\n");
      out.write("                    <a href=\"clientSupprimer.jsp?id=");
      out.print( rs.getInt("iduser"));
      out.write("\" class=\"btn btn-danger btn-sm\">Supprimer</a>\n");
      out.write("                </td>\n");
      out.write("            </tr>\n");
      out.write("            ");
 } 
      out.write("\n");
      out.write("        </table>\n");
      out.write("            \n");
      out.write("        \n");
      out.write("    </div> \n");
      out.write("            \n");
      out.write("            \n");
      out.write("            \n");
      out.write("            \n");
      out.write("             <hr>\n");
      out.write("        \n");
      out.write("        <div class=\"\" style=\"width:100%; padding: 50px;\">\n");
      out.write("            <div class=\"row\">\n");
      out.write("                <div class=\"column_three\">\n");
      out.write("                    <h1 class=\"text-center\">Nos Services</h1>\n");
      out.write("                    <p class=\"text-center\">Voitures haut de gammes</p><hr/>\n");
      out.write("                    <p class=\"text-center\">Location avec conducteur</p><hr/>\n");
      out.write("                    <p class=\"text-center\">Location longue durée</p><hr/>\n");
      out.write("                    <p class=\"text-center\">Location partout à Madagascar</p>\n");
      out.write("                </div>\n");
      out.write("                <div class=\"column_three\">\n");
      out.write("                    <h1 class=\"text-center\">Fiaratech</h1>\n");
      out.write("                    <p>Découvrir Madagascar avec une voiture de location est chose facile, et même si le pays est grand, on peut atteindre les 4 coins en quelques moments. Fiaratech vous offre les tarifs les plus bas de marché. Nous vous proposons un parc automobile varié partout un univers</p>\n");
      out.write("                </div>\n");
      out.write("                <div class=\"column_three\">\n");
      out.write("                    <h1 class=\"text-center\" >Contact Form</h1>\n");
      out.write("                    <h6 class=\"text-center\">Reste toujours avec nous!</h6>\n");
      out.write("                    <p>JEE Design</p>\n");
      out.write("                    <p>ENI Fianarantsoa</p>\n");
      out.write("                    <p>Phone: 2658897/64784187541/64875487</p>\n");
      out.write("                    <p>Copyright ¢2014 <em style=\"color:brown\">JEE Design</em></p>\n");
      out.write("                    <p>All Request Reserved</p>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write("\n");
      out.write("    \n");
      out.write("        \n");
      out.write("      \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write("    \n");
      out.write("    \n");
      out.write("    \n");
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
