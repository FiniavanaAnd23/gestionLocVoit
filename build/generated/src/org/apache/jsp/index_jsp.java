package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class index_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <link href=\"css/bootstrap.min.css\" rel=\"stylesheet\" type=\"text/css\" />\n");
      out.write("        \n");
      out.write("        <title>JSP Page</title>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write('\n');
      out.write("\n");
      out.write("\n");
      out.write("\n");

    //connection a la bd
        Connection con;
        String url="jdbc:mysql://localhost:3306/registos?zeroDateTimeBehavior=convertToNull";
        String Driver="com.mysql.jdbc.Driver";
        String user="root";
        String clave="password";
        
        Class.forName(Driver);
        con = DriverManager.getConnection(url,user,clave);
        
        PreparedStatement ps;
        ResultSet rs;
        ps=con.prepareStatement("select * from usuario");
        rs=ps.executeQuery(); 
    
    
      out.write("\n");
      out.write("    \n");
      out.write("    <br><br/>\n");
      out.write("    \n");
      out.write("    <div class=\"container\" style=\"width: 100%;margin-top: -20px;padding: 50px;\n");
      out.write("\">\n");
      out.write("        <h1>Listar de Registro</h1>\n");
      out.write("        <hr>\n");
      out.write("        \n");
      out.write("        <a style=\"position: relative;\" class=\"btn btn-success btn-lg\" href=\"Agregar.jsp\">Nuevo Registro</a>\n");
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
      out.write("                <th class=\"text-center\">ID</th>\n");
      out.write("                <th class=\"text-center\">NOM</th>\n");
      out.write("                <th class=\"text-center\">PRENOM</th>\n");
      out.write("                <th class=\"text-center\">ACTION</th>\n");
      out.write("            </tr>\n");
      out.write("            ");

        //search
        //        Statement stat = null;
          //      ResultSet res = null;
           //     stat = con.createStatement();
             //   String query = request.getParameter("q");
               // String data;
                //if(query!=null) {
                //data = "select * from utilisateur where nom like '%"+query+"%' or prenom like '%"+query+"%'";
                //} else {
               // data = " select * from utilisateur order by Id desc";
                //}
                //res = stat.executeQuery(data);
                
        //fin search
                while(rs.next()){
            
      out.write("\n");
      out.write("            \n");
      out.write("            \n");
      out.write("            <tr>\n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getInt("Id"));
      out.write("</td>\n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getString("DNI"));
      out.write("</td>\n");
      out.write("                <td class=\"text-center\">");
      out.print( rs.getString("Nombres"));
      out.write("</td>\n");
      out.write("                <td class=\"text-center\">\n");
      out.write("                    <a href=\"Editar.jsp?id=");
      out.print( rs.getInt("Id"));
      out.write("\" class=\"btn btn-warning btn-sm\">Editar</a>\n");
      out.write("                    <a href=\"Delete.jsp?id=");
      out.print( rs.getInt("Id"));
      out.write("\" class=\"btn btn-danger btn-sm\">Eliminar</a>\n");
      out.write("                </td>\n");
      out.write("            </tr>\n");
      out.write("            ");
 } 
      out.write("\n");
      out.write("        </table>\n");
      out.write("        \n");
      out.write("    </div>\n");
      out.write("        <script src=\"js/query.js\" type=\"text/javascript\"></script>\n");
      out.write("        <script src=\"js/bootstrap.min.js\" type=\"text/javascript\"></script>\n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write(" ");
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
