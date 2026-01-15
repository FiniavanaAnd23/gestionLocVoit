package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class voitureModifier_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("        <link href=\"css/bootstrap.min.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>Modification Voiture</title>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("\n");
      out.write("         ");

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
        int id = Integer.parseInt(request.getParameter("id"));
        ps=con.prepareStatement("select * from voiture where id="+id);
        rs=ps.executeQuery(); 
        while(rs.next()) { 
        
    
      out.write("\n");
      out.write("\n");
      out.write("    \n");
      out.write("        <div class=\"container\">\n");
      out.write("            <h1>Modification De Voiture</h1>\n");
      out.write("            <hr>\n");
      out.write("            <form action=\"\" method=\"post\" class=\"form-control\" style=\"width: 600px; height: 580px\">\n");
      out.write("                ID:\n");
      out.write("                <input type=\"text\" readOnly=\"\" class=\"form-control\" value=\"");
      out.print( rs.getInt("id"));
      out.write("\" />\n");
      out.write("                Matricule:\n");
      out.write("                <input type=\"text\" name=\"MATRICULE\" class=\"form-control\" value=\"");
      out.print( rs.getString("matricule"));
      out.write("\"/>\n");
      out.write("                Marque:\n");
      out.write("                <input type=\"text\" name=\"MARQUE\" class=\"form-control\" value=\"");
      out.print( rs.getString("marque"));
      out.write("\" />\n");
      out.write("                Modèle:\n");
      out.write("                <input type=\"text\" name=\"MODELE\" class=\"form-control\" value=\"");
      out.print( rs.getString("modele"));
      out.write("\" />\n");
      out.write("                Kilomètrage:\n");
      out.write("                <input type=\"text\" name=\"KM\" class=\"form-control\" value=\"");
      out.print( rs.getString("km"));
      out.write("\" />\n");
      out.write("                Année:\n");
      out.write("                <input type=\"date\" name=\"ANNEE\" class=\"form-control\" value=\"");
      out.print( rs.getString("date"));
      out.write("\" />\n");
      out.write("                Carburant:\n");
      out.write("                <input type=\"text\" name=\"CARBURANT\" class=\"form-control\" value=\"");
      out.print( rs.getString("carburant"));
      out.write("\" />\n");
      out.write("                Prix:\n");
      out.write("                <input type=\"text\" name=\"PRIX\" class=\"form-control\" value=\"");
      out.print( rs.getString("prix"));
      out.write("\" />\n");
      out.write("                Image\n");
      out.write("                <input type=\"text\" name=\"IMAGE\" class=\"form-control\" value=\"");
      out.print( rs.getString("image"));
      out.write("\" />\n");
      out.write("                \n");
      out.write("                \n");
      out.write("                <input style=\"position: absolute;top: 100px;left: 55%\" type=\"submit\" value=\"Enregistrer\" class=\"btn btn-primary btn-lg\" />\n");
      out.write("                <p style=\"position: absolute;top: 170px;left: 55%;\"><a href=\"client-gestion.jsp\" class=\"btn btn-dark btn-lg\" >Annuler</a></p>\n");
      out.write("                \n");
      out.write("            </form>        \n");
      out.write("        </div>\n");
      out.write("    \n");
      out.write("    ");

        }
    
      out.write("\n");
      out.write("        \n");
      out.write("\n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write("\n");


        // comment faire pour enregistrer une variable de type int
        //variable qui doit être int 
        String matricule, km, prix;
        //variable string
        String marque, modele, annee, carburant, image;
        
        //comment faire pour le variable de type int 
        //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
        matricule = request.getParameter("MATRICULE");
        marque = request.getParameter("MARQUE");
        modele = request.getParameter("MODELE");
        km = request.getParameter("KM");
        annee =request.getParameter("ANNEE");
        carburant =request.getParameter("CARBURANT");
        prix =request.getParameter("PRIX");
        image = request.getParameter("IMAGE");
        if( matricule!=null && marque!=null && modele!= null && km!=null && annee!=null && carburant!=null && prix!=null && image!=null) {            
            ps=con.prepareStatement("update voiture set matricule='"+matricule+"', marque='"+marque+"', modele='"+modele+"', km='"+km+"', annee='"+annee+"', carburant='"+carburant+"', prix='"+prix+"', image='"+image+"' where id="+id);
            ps.executeUpdate();
            response.sendRedirect("voiture-gestion.jsp");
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
