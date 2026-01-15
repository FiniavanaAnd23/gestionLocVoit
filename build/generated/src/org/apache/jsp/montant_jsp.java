package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.text.*;
import java.util.*;
import java.sql.*;
import java.sql.*;

public final class montant_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("        <title>Accueil Admin</title>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <meta http-equiv=\"X-UA-Compatible\" content=\"IE-edge\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("        <link href=\"css/bootstrap.min.css\" rel=\"stylesheet\" type=\"text/css\" />\n");
      out.write("        <link rel=\"stylesheet\" href=\"css/style.css\" type=\"text/css\" />\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");

            String matricule = request.getParameter("matricule");
            String form_date = request.getParameter("form_date");
            String to_date = request.getParameter("to_date");

            //entre date qui ne marche pas encore
            Statement stat = con.createStatement();
            String Sql;
            if(matricule!=null && form_date!=null && to_date!=null) {
                Sql = "select * from location where date between '"+form_date+"' and '"+to_date+"' and matricule="+matricule+"";
                        // ou Sql = "select * from location where date >='"+form_date+"' and date <= '"+to_date+"' and matricule="+matricule+"";
            } else {
                Sql = "select * from location"; 
            } 
            ResultSet rs = stat.executeQuery(Sql);
            
      out.write("\n");
      out.write("<table class=\"table table-bordered\">\n");
      out.write("                <tr>\n");
      out.write("                    <th class=\"text-center\">Locataire</th>\n");
      out.write("                    <th class=\"text-center\">Date Location</th>\n");
      out.write("                    <th class=\"text-center\">Loyer Journalier</th>\n");
      out.write("                    <th class=\"text-center\">Nombre de jours</th>\n");
      out.write("                    <th class=\"text-center\">Montant</th>\n");
      out.write("                </tr>\n");
      out.write("                ");
 
                //rs = ps.executeQuery();
                while(rs.next()){
                
      out.write("\n");
      out.write("                \n");
      out.write("                    <td class=\"text-center\">");
      out.print( rs.getString("iduser"));
      out.write("</td>\n");
      out.write("                    <td class=\"text-center\">");
      out.print( rs.getString("date"));
      out.write("</td>\n");
      out.write("                    <td class=\"text-center\">");
      out.print( rs.getString("prix"));
      out.write("</td>\n");
      out.write("                    <td class=\"text-center\" onblur=\"calculTotal(this)\">");
      out.print( rs.getString("nbj"));
      out.write("</td>\n");
      out.write("                    <td class=\"text-center\">\n");
      out.write("                        \n");
      out.write("                    </td>\n");
      out.write("                \n");
      out.write("               \n");
      out.write("                ");
 } 
      out.write(" \n");
      out.write("                 \n");
      out.write("                    <th class=\"noborder\"></th>\n");
      out.write("                    <th class=\"noborder\"></th>\n");
      out.write("                    <th class=\"noborder\"></th>                    \n");
      out.write("                    <th class=\"text-center\">TOTAL</th>\n");
      out.write("                    <th class=\"text-center\">\n");
      out.write("                        ");

                PreparedStatement ps;
                ps = con.prepareStatement("select SUM(prix*nbj) as totalPrix from location");
                        rs = ps.executeQuery();
                        while(rs.next()) {
                        
      out.write("\n");
      out.write("                        ");
      out.print( rs.getString("totalPrix"));
      out.write("\n");
      out.write("                        \n");
      out.write("                    </th>\n");
      out.write("                ");
 } 
      out.write("\n");
      out.write("                \n");
      out.write("            </table> \n");
      out.write("    </body>\n");
      out.write("</html>\n");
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
