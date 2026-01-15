package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class connexionko_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>Connexionko</title>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <meta http-equiv=\"X-UA-Compatible\" content=\"IE-edge\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("        \n");
      out.write("        <link rel=\"stylesheet\" href=\"css/bootstrap.css\" type=\"text/css\"/>\n");
      out.write("        <link rel=\"stylesheet\" href=\"css/style.css\" type=\"text/css\" />\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("         <ul>\n");
      out.write("            <li><a href=\"#contact\">Contactez-nous</a></li>\n");
      out.write("            <li><a href=\"#equipe\">Notre équipe</a></li>\n");
      out.write("            <li class=\"location\">\n");
      out.write("                <a href=\"javascript:void(0)\" class=\"locationbtn\">Effectuer une location</a>\n");
      out.write("                <div class=\"location-content\">\n");
      out.write("                    <a href='#'>Véhicules léger</a>\n");
      out.write("                    <a href='#'>Véhicules lourd</a>\n");
      out.write("                    <a href='#'>Voitures de luxe</a>\n");
      out.write("                </div>\n");
      out.write("            </li>\n");
      out.write("            <li><a class=\"\" href=\"#accueil\">Accueil</a></li>\n");
      out.write("            \n");
      out.write("        </ul>\n");
      out.write("        \n");
      out.write("            <img class=\"fakeimg\" src=\"img/2.jpg\" style=\"height:300px;\">\n");
      out.write("            \n");
      out.write("            \n");
      out.write("            <div class=\"card2\">\n");
      out.write("            <div class=\"row\">\n");
      out.write("  <div class=\"column_two\">\n");
      out.write("      \n");
      out.write("      <center><p style=\"color: brown; font-size: 30px;\">Se connecter</p> </center>\n");
      out.write("      <center>\n");
      out.write("          <form method=\"POST\" action=\"Login\">\n");
      out.write("              <input type=\"text\" name=\"LOGIN\" value=\"\" placeholder=\"Nom d'utilisateur\" style=\"height: 40px;\n");
      out.write("            width: 55%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\"/>\n");
      out.write("              <input type=\"password\" name=\"PASSWORD\" value=\"\" placeholder=\"Mot de passe\" style=\"height: 40px;\n");
      out.write("            width: 55%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\">\n");
      out.write("              <br/>\n");
      out.write("              <input type=\"submit\" value=\"Se connecter\" style=\"\n");
      out.write("  background-color: brown;\n");
      out.write("  color: white;\n");
      out.write("  padding: 12px 20px;\n");
      out.write("  border: none;\n");
      out.write("  border-radius: 4px;\n");
      out.write("  cursor: pointer;\n");
      out.write("  float: right;\n");
      out.write("  position: absolute;\n");
      out.write("  left: 375px;\n");
      out.write("            \"/>\n");
      out.write("              \n");
      out.write("            </form>\n");
      out.write("          <br/><br/>\n");
      out.write("          <p>Click on the \"x\" symbol to close the alert message.</p>\n");
      out.write("<div class=\"alert\">\n");
      out.write("  <span class=\"closebtn\" onclick=\"this.parentElement.style.display='none';\">&times;</span> \n");
      out.write("  <strong>Danger!</strong> Indicates a dangerous or potentially negative action.\n");
      out.write("</div>\n");
      out.write("      </center>\n");
      out.write("  </div>\n");
      out.write("  \n");
      out.write("  <div class=\"column_two\">\n");
      out.write("      \n");
      out.write("      <center><p style=\"color: brown; font-size: 30px;\">S'inscrire</p> </center>\n");
      out.write("      <form action=\"\" method=\"POST\">\n");
      out.write("          <center>\n");
      out.write("          <input type=\"text\" name=\"CIN\" placeholder=\"Numéro de CIN\" style=\"height: 40px;\n");
      out.write("            width: 55%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\">\n");
      out.write("          \n");
      out.write("          <input type=\"text\" name=\"NOM\" placeholder=\"Nom\" style=\"height: 40px;\n");
      out.write("            width: 55%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\">\n");
      out.write("          \n");
      out.write("          <input type=\"text\" name=\"PRENOM\" placeholder=\"Prénom\" style=\"height: 40px;\n");
      out.write("            width: 55%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\">\n");
      out.write("          \n");
      out.write("          <input type=\"email\" name=\"MAIL\" placeholder=\"Email\" style=\"height: 40px;\n");
      out.write("            width: 55%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\">\n");
      out.write("          \n");
      out.write("          <input type=\"text\" name=\"LOGIN\" placeholder=\"Nom d'utilisateur\" style=\"height: 40px;\n");
      out.write("            width: 55%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\" >\n");
      out.write("          \n");
      out.write("          <input type=\"password\" name=\"PASSWORD\" placeholder=\"Mot de passe\" style=\"height: 40px;\n");
      out.write("            width: 55%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\" >\n");
      out.write("          \n");
      out.write("          <input type=\"text\" name=\"ADRESSE\" placeholder=\"Ville\" style=\"height: 40px;\n");
      out.write("            width: 55%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\">\n");
      out.write("          \n");
      out.write("          <input type=\"text\" name=\"ROLE\" placeholder=\"user\" style=\"height: 40px;\n");
      out.write("            width: 55%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\">\n");
      out.write("          \n");
      out.write("          \n");
      out.write("             \n");
      out.write("          <br/>\n");
      out.write("          <input type=\"submit\" value=\"S'inscrire\" style=\"\n");
      out.write("  background-color: brown;\n");
      out.write("  color: white;\n");
      out.write("  padding: 12px 20px;\n");
      out.write("  border: none;\n");
      out.write("  border-radius: 4px;\n");
      out.write("  cursor: pointer;\n");
      out.write("  float: right;\n");
      out.write("  position: absolute;\n");
      out.write("  right: 185px;\"/>\n");
      out.write("          </center>\n");
      out.write("          \n");
      out.write("      </form>\n");
      out.write("      \n");
      out.write("      \n");
      out.write("  </div>\n");
      out.write("  \n");
      out.write("  \n");
      out.write("</div> \n");
      out.write("            </div>\n");
      out.write("            \n");
      out.write("            \n");
      out.write("     \n");
      out.write("              <div style=\"background-color: #333; width: 100%; padding: 15px; color: #ccc\">\n");
      out.write("                  <div class=\"row\">\n");
      out.write("                    <div class=\"column_four\">\n");
      out.write("                       <center><h3 style=\"color: white;\">A Propos De Nous</h3></center>                       \n");
      out.write("                       <p>Fiaratech est une compagnie de location de voiture fondé en 2019. Le chiffre d'affaire est aux alentoures de 75.000.000 Ariary par an. On dispose d'une cinquantaine de véhicule divisés en voiture, véhicules lours et voitures de luxe.</p>                        \n");
      out.write("                    </div>\n");
      out.write("                    <div class=\"column_four\">\n");
      out.write("                       <center><h3 style=\"color: white;\">Nous Contacter</h3></center>                        \n");
      out.write("                       <p> <strong>Telephone :</strong> 0320122200/0325689478/0321546878</p>\n");
      out.write("                       <p> <strong>Adresse :</strong> ENI Fianarantsoa</p>\n");
      out.write("        <p style=\"position: relative; margin-left:25%;\">MADAGASCAR</p>                       \n");
      out.write("                       \n");
      out.write("                       <p> <strong>Email : </strong> contact@fiaratech.com</p>                       \n");
      out.write("                    </div>\n");
      out.write("                    <div class=\"column_four\">\n");
      out.write("                       <center><h3 style=\"color: white;\">Réseaux Sociaux</h3></center>\n");
      out.write("                       <p>Mettez vos messages <em style=\"color:brown\">TWEET</em> ici. Rendez le agréable pour retirer les autres pour lire.</p>\n");
      out.write("                       <p>Mettez à jours <em style=\"color:brown\">votre statut</em> ici. Rendez le agréable pour retirer les autres pour ecrire.</p>\n");
      out.write("                    </div>\n");
      out.write("                      <div class=\"column_four\">\n");
      out.write("                       <center><h3 style=\"color: white;\">Newsletter</h3></center>  \n");
      out.write("                       <p>En s'inscrivant à la Newsletter de notre compagnie, vous serez toujours à jour de notre dernière promotion, affaire, inventaire de voitures.</p>\n");
      out.write("                       <input type='email' name=\"mail\" placeholder=\"Taper votre adresse Email\" style=\"height: 40px;\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-top: 4px;\n");
      out.write("            margin-bottom: 18px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 4px;\n");
      out.write("            resize: vertical;\"/>\n");
      out.write("                       <input type=\"submit\" name=\"\" value=\"S'inscrire\" style=\"\n");
      out.write("  background-color: brown;\n");
      out.write("  color: white;\n");
      out.write("  padding: 12px 20px;\n");
      out.write("  border: none;\n");
      out.write("  border-radius: 4px;\n");
      out.write("  cursor: pointer;\n");
      out.write("  float: right;\"/>\n");
      out.write("                      </div>\n");
      out.write("                  </div>\n");
      out.write("                  \n");
      out.write("                  </div>\n");
      out.write("              </div>\n");
      out.write("    </body>\n");
      out.write("</html>\n");

    //connection a la bd
        Connection con;
        String url="jdbc:mysql://localhost:3306/gestionLocationVoiture?zeroDateTimeBehavior=convertToNull";
        String Driver="com.mysql.jdbc.Driver";
        String user="root";
        String clave="password";
        
        Class.forName(Driver);
        con = DriverManager.getConnection(url,user,clave);
        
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
            response.sendRedirect("connexionok.jsp");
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
