package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.text.*;
import java.util.*;
import java.sql.*;
import java.sql.*;

public final class effectif_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>JSP Page</title>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <meta http-equiv=\"X-UA-Compatible\" content=\"IE-edge\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("        <link href=\"css/bootstrap.min.css\" rel=\"stylesheet\" type=\"text/css\" />\n");
      out.write("        <link href=\"css/style.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("       \n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        <div class=\"container\" style=\"width: 100%;margin-top: -20px;padding: 50px;\">            \n");
      out.write("            <h3>Effectif Et Montant Total Des Locations Par Voitures</h3>\n");
      out.write("            <hr>\n");
      out.write("            <form method=\"post\" action=\"\">\n");
      out.write("                <div style=\"position: relative; margin-top: 3%;left: 0%; width: 600px;\" >\n");
      out.write("                    <div class=\"form-group\">\n");
      out.write("                        <div class=\"input-group\" >\n");
      out.write("                            <label class=\"form-control-lg\">Date de</label>                            \n");
      out.write("                            <input style=\"border-radius: 4px; \" type=\"date\" name=\"date_form\" class=\"form-control\" id=\"datepicker\" autocomplete=\"off\" >\n");
      out.write("                            <label class=\"form-control-lg\">A Date</label>\n");
      out.write("                            <input style=\"border-radius: 4px;\" type=\"date\" name=\"date_to\" class=\"form-control\" id=\"datepicker1\" autocomplete=\"off\">\n");
      out.write("                            <div class=\"input-group-btn\">\n");
      out.write("                                <button type=\"submit\" value=\"Lister\" class=\"btn btn-primary \">Lister</button>\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("            </form>\n");
      out.write("            ");

            String date_form = request.getParameter("date_form");
            String date_to = request.getParameter("date_to");

            //entre date qui ne marche pas encore
            Statement stm = con.createStatement();
            String Sql1;
            if(date_form!=null && date_to!=null) {
                Sql1 = "select * from voiture where annee between '"+date_form+"' and '"+date_to+"' ";
                        // ou Sql = "select * from location where date >='"+form_date+"' and date <= '"+to_date+"' and matricule="+matricule+"";
            } else {
                Sql1 = "select * from voiture"; 
            } 
            ResultSet rs = stm.executeQuery(Sql1);
            
      out.write("\n");
      out.write("            <table class=\"table table-bordered\">\n");
      out.write("                <tr>\n");
      out.write("                    <th class=\"text-center\">Effectif</th>\n");
      out.write("                </tr>\n");
      out.write("                ");

                while(rs.next()){
                
      out.write("\n");
      out.write("                <tr>\n");
      out.write("                    ");
 
                        String q = "select count(V.matricule) as compte from voiture V";
                        PreparedStatement pst = con.prepareStatement(q);
                        ResultSet rt = pst.executeQuery();
                        while(rt.next()){
                    
      out.write("\n");
      out.write("                    <td class=\"text-center\">");
      out.print( rt.getInt("compte"));
      out.write("</td>\n");
      out.write("                    ");
      out.write("\n");
      out.write("                </tr>\n");
      out.write("                ");
 } 
      out.write("\n");
      out.write("                ");
 } 
      out.write("                \n");
      out.write("            </table>\n");
      out.write("        </div>\n");
      out.write("\n");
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
