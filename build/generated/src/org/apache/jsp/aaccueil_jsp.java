package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.text.*;
import java.util.*;
import java.sql.*;
import java.sql.*;

public final class aaccueil_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>Accueil Admin</title>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <meta http-equiv=\"X-UA-Compatible\" content=\"IE-edge\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("        <link href=\"css/bootstrap.min.css\" rel=\"stylesheet\" type=\"text/css\" />\n");
      out.write("        <link href=\"css/style.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <!--iil faudrait que je télécharge le jquery par ici-->\n");
      out.write("        <!--<link rel=\"stylesheet\" href=\"https://code.jquery.com/ui/1.11.2/themes/smoothness/jquery-ui.css\"/>-->\n");
      out.write("        \n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        ");
      out.write("\n");
      out.write("        ");
      out.write("\n");
      out.write("        ");
      org.apache.jasper.runtime.JspRuntimeLibrary.include(request, response, "headeradmin.jsp", out, false);
      out.write("\n");
      out.write("        ");
      out.write("    \n");
      out.write("        ");
  
        PreparedStatement ps;
        ResultSet rs;
        
      out.write("\n");
      out.write("        <!--<br><br/>-->\n");
      out.write("        <div class=\"container\" style=\"width: 100%;margin-top: -20px;padding: 50px;\">\n");
      out.write("        \n");
      out.write("            <h1>Liste Des Locataires</h1>\n");
      out.write("            <div style=\"float: right; margin-top: -5%;\" >\n");
      out.write("                <div class=\"\">\n");
      out.write("                    <form name=\"GestionLocationVOITURE\" action=\"/GestionLocationVOITURE/pdfalocation\">\n");
      out.write("                        <div class=\"\">\n");
      out.write("                        <div class=\"\">\n");
      out.write("                            <button type=\"submit\" value=\"PDF\" name=\"btnver\" class=\"btn btn-dark btn-lg\">PDF</button>\n");
      out.write("                        </div>\n");
      out.write("                        </div>\n");
      out.write("                    </form>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("            <hr>\n");
      out.write("            <br><br>\n");
      out.write("            \n");
      out.write("            <form method=\"post\" action=\"\">\n");
      out.write("                <div class=\"form-group\" style=\"margin-top:-5%;\">\n");
      out.write("                    <label class=\"form-control-lg\">Voiture</label>\n");
      out.write("                    <select name=\"matricule\" class=\"form-control-lg\" style=\"width: 25%;\">\n");
      out.write("                        <option value=\"disabled selected\" class=\"form-control-lg\" >Choisissez la voiture</option>\n");
      out.write("                        ");

                        ps = con.prepareStatement("select * from voiture");
                        rs = ps.executeQuery();
                        while(rs.next()) {
                        
      out.write("\n");
      out.write("                        <option value=\"");
      out.print(rs.getString("matricule") );
      out.write("\" class=\"form-control-lg\" >");
      out.print(rs.getString("matricule"));
      out.write("</option>\n");
      out.write("                        ");
 } 
      out.write("\n");
      out.write("                    </select>\n");
      out.write("                </div>\n");
      out.write("                <div  >\n");
      out.write("                    <div class=\"\">\n");
      out.write("                        <div class=\"form-group\" style=\"float: right; width: 30%; margin-top: -8%;margin-bottom: 2%; right: -20%\">\n");
      out.write("                            <label class=\"form-control-lg\">Date de</label>                            \n");
      out.write("                            <input style=\" margin-top: -5%;\" type=\"date\" name=\"form_date\" class=\"form-control\" id=\"datepicker\" autocomplete=\"off\" >\n");
      out.write("                            <label class=\"form-control-lg\">A Date</label>\n");
      out.write("                            <input style=\" margin-top: -5%;\" type=\"date\" name=\"to_date\" class=\"form-control\" id=\"datepicker1\" autocomplete=\"off\">\n");
      out.write("                            <div class=\"\">\n");
      out.write("                                <button type=\"submit\" value=\"Lister\" class=\"btn btn-primary\" style=\" margin-top: 5%; float: right;\">Lister</button>\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("                    </div>\n");
      out.write("                </div>\n");
      out.write("            </form>\n");
      out.write("            \n");
      out.write("            \n");
      out.write("            ");

            String matricule = request.getParameter("matricule");
            String form_date = request.getParameter("form_date");
            String to_date = request.getParameter("to_date");

            //entre date qui ne marche pas encore
            Statement stat = con.createStatement();
            String Sql;
            if(matricule!=null && form_date!=null && to_date!=null) {
                Sql = "select * from location where date between '"+form_date+"' and '"+to_date+"' and matricule='"+matricule+"'";
                        // ou Sql = "select * from location where date >='"+form_date+"' and date <= '"+to_date+"' and matricule="+matricule+"";
            } else {
                Sql = "select * from location order by id desc"; 
            } 
            rs = stat.executeQuery(Sql);
            
      out.write("\n");
      out.write("\n");
      out.write("            \n");
      out.write("            <table class=\"table table-bordered\">\n");
      out.write("                <tr>\n");
      out.write("                    <th class=\"text-center\">Locataire</th>\n");
      out.write("                    <th class=\"text-center\">Voiture</th>\n");
      out.write("                    <th class=\"text-center\">Date Location</th>\n");
      out.write("                    <th class=\"text-center\">Loyer Journalier</th>\n");
      out.write("                    <th class=\"text-center\">Nombre de jours</th>\n");
      out.write("                    <th class=\"text-center\">Montant</th>\n");
      out.write("                </tr>\n");
      out.write("                ");
 
                //rs = ps.executeQuery();
                while(rs.next()){
                
      out.write("\n");
      out.write("                <tr>\n");
      out.write("                    <td class=\"text-center\">");
      out.print( rs.getString("iduser"));
      out.write("</td>\n");
      out.write("                    <td class=\"text-center\">");
      out.print( rs.getString("matricule"));
      out.write("</td>\n");
      out.write("                    <td class=\"text-center\">");
      out.print( rs.getString("date"));
      out.write("</td>\n");
      out.write("                    <td class=\"text-center\"><label name=\"");
      out.print( rs.getInt("prix"));
      out.write('"');
      out.write('>');
      out.print( rs.getInt("prix"));
      out.write("</label></td>\n");
      out.write("                    <td class=\"text-center\" onblur=\"calculTotal(this)\"><label name=\"");
      out.print( rs.getInt("nbj"));
      out.write('"');
      out.write('>');
      out.print( rs.getInt("nbj"));
      out.write("</label></td>\n");
      out.write("                    <td class=\"text-center\">\n");
      out.write("                        <label name=\"total\">\n");
      out.write("                             ");
      out.write("\n");
      out.write("                             ");
 
                             int prix = 
                                     rs.getInt("prix"); 
                             int nbj = rs.getInt("nbj");
                             int montant = prix * nbj;
                            
      out.write("\n");
      out.write("                            ");
      out.print( montant );
      out.write("\n");
      out.write("                        </label>\n");
      out.write("                    </td>\n");
      out.write("                </tr>\n");
      out.write("\n");
      out.write("                \n");
      out.write("                ");
 }  
      out.write(" \n");
      out.write("                 <tr style=\"border:0\">\n");
      out.write("                    <th class=\"noborder\"></th>\n");
      out.write("                    <th class=\"noborder\"></th>\n");
      out.write("                    <th class=\"noborder\"></th>                    \n");
      out.write("                    <th class=\"noborder\"></th>                    \n");
      out.write("                    <th class=\"text-center\">TOTAL</th>\n");
      out.write("                    <th class=\"text-center\">\n");
      out.write("                        ");
      out.write("\n");
      out.write("                        ");

                        String Stt = "select sum(location.prix * location.nbj) as montantTotal from location order by id desc";                         
                        ResultSet ras = stat.executeQuery(Stt);
                        while(ras.next()){
      out.write("\n");
      out.write("                            ");
      out.print( ras.getInt("montantTotal") );
      out.write("\n");
      out.write("                       ");
 }
                        
      out.write("\n");
      out.write("                    </th>\n");
      out.write("                </tr>\n");
      out.write("                <style>\n");
      out.write("                    th.noborder{\n");
      out.write("                        visibility: hidden;\n");
      out.write("                    }\n");
      out.write("                </style>\n");
      out.write("                \n");
      out.write("            </table>\n");
      out.write("        </div>\n");
      out.write("                \n");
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
      out.write("\n");
      out.write("            <table class=\"table table-bordered\">\n");
      out.write("                <tr>\n");
      out.write("                    <th class=\"text-center\">Voiture</th>\n");
      out.write("                    <th class=\"text-center\">Effectif</th>\n");
      out.write("                    <th class=\"text-center\">Total</th>\n");
      out.write("                </tr>\n");
      out.write("                ");
      out.write("\n");
      out.write("                <tr>\n");
      out.write("                    ");
 
                        String q = "select voiture.matricule as matricule, count(voiture.matricule) as effectif, sum(location.nbj * location.prix) as total from location,voiture where location.matricule=voiture.matricule group by voiture.matricule order by voiture.matricule";
                        PreparedStatement pst = con.prepareStatement(q);
                        ResultSet rt = pst.executeQuery();
                        while(rt.next()){
                    
      out.write("\n");
      out.write("                    <td class=\"text-center\">");
      out.print( rt.getString("matricule"));
      out.write("</td>\n");
      out.write("                    <td class=\"text-center\">");
      out.print( rt.getInt("effectif"));
      out.write("</td>\n");
      out.write("                    <td class=\"text-center\">");
      out.print( rt.getInt("total"));
      out.write("</td>\n");
      out.write("                </tr>\n");
      out.write("                ");
 } 
      out.write("\n");
      out.write("                ");
      out.write("                \n");
      out.write("            </table>\n");
      out.write("        </div>\n");
      out.write("       \n");
      out.write("        ");
      out.write("\n");
      out.write("    \n");
      out.write("        <script src=\"js/jquery-3.4.1.min.js\" type=\"text/javascript\">\n");
      out.write("            $(function() {\n");
      out.write("                $(\"#datepicker\").datepicker({changeMonth: true, changeYear: true});\n");
      out.write("                $(\"#datepicker\").datepicker({\"option\", \"dateFormat\",\"yyyy-mm-dd\"});\n");
      out.write("            });\n");
      out.write("        </script>\n");
      out.write("        <script src=\"js/jquery-3.4.1.min.js\" type=\"text/javascript\">\n");
      out.write("            $(function() {\n");
      out.write("                $(\"#datepicker1\").datepicker({changeMonth: true, changeYear: true});\n");
      out.write("                $(\"#datepicker1\").datepicker({\"option\", \"dateFormat\",\"yyyy-mm-dd\"});\n");
      out.write("            });\n");
      out.write("        </script>\n");
      out.write("        <script src=\"js/jquery-3.4.1.min.js\" type=\"text/javascript\">\n");
      out.write("            function calculTotal(champ)\n");
      out.write("                {\n");
      out.write("                    document.form.elements[\"total\"].value = champ.value * document.form.elements[\"prix\"].Value;\n");
      out.write("                }\n");
      out.write("        </script>\n");
      out.write("    </body>\n");
      out.write("    \n");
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
