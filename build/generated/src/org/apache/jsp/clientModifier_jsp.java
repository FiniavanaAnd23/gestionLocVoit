package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class clientModifier_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("        <link href=\"css/bootstrap.min.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>Modification Clients</title>\n");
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
        ps=con.prepareStatement("select * from utilisateur where id="+id);
        rs=ps.executeQuery(); 
        while(rs.next()) { 
        
    
      out.write("\n");
      out.write("\n");
      out.write("    \n");
      out.write("        <div class=\"container\">\n");
      out.write("            <center><h1>Modification Du Client</h1></center>\n");
      out.write("            <hr>\n");
      out.write("            <form action=\"\" method=\"post\" class=\"form-control\" style=\"position:absolute; left: 20%;width: 600px; height: 580px\">\n");
      out.write("                ID:\n");
      out.write("                <input type=\"text\" readonly=\"readonly\" class=\"form-control\" value=\"");
      out.print( rs.getInt("id"));
      out.write("\" />\n");
      out.write("                CIN:\n");
      out.write("                <input type=\"text\" name=\"CIN\" class=\"form-control\" value=\"");
      out.print( rs.getString("cin"));
      out.write("\"/>\n");
      out.write("                Nom:\n");
      out.write("                <input type=\"text\" name=\"NOM\" class=\"form-control\" value=\"");
      out.print( rs.getString("nom"));
      out.write("\"/>\n");
      out.write("                Prénom:\n");
      out.write("                <input type=\"text\" name=\"PRENOM\" class=\"form-control\" value=\"");
      out.print( rs.getString("prenom"));
      out.write("\"/>\n");
      out.write("                Email:\n");
      out.write("                <input type=\"email\" name=\"MAIL\" class=\"form-control\" value=\"");
      out.print( rs.getString("mail"));
      out.write("\"/>\n");
      out.write("                Nom d'utilisateur:\n");
      out.write("                <input type=\"text\" name=\"LOGIN\" class=\"form-control\" value=\"");
      out.print( rs.getString("login"));
      out.write("\"/>\n");
      out.write("                Mot de passe:\n");
      out.write("                <input type=\"password\" name=\"PASSWORD\" class=\"form-control\" value=\"");
      out.print( rs.getString("password"));
      out.write("\" />\n");
      out.write("                Adresse:\n");
      out.write("                <input type=\"text\" name=\"ADRESSE\" class=\"form-control\" value=\"");
      out.print( rs.getString("adresse"));
      out.write("\"/>\n");
      out.write("                Rôle\n");
      out.write("                <input type=\"text\" name=\"ROLE\" class=\"form-control\" value=\"");
      out.print( rs.getString("role"));
      out.write("\" />\n");
      out.write("                \n");
      out.write("                <input style=\"position: absolute;top: 30px;left: 105%\" type=\"submit\" value=\"Enregistrer\" class=\"btn btn-primary btn-lg\" />\n");
      out.write("                <p style=\"position: absolute;top: 100px;left: 105%;\"><a href=\"client-gestion.jsp\" class=\"btn btn-dark btn-lg\" >Annuler</a></p>\n");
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
            ps=con.prepareStatement("update utilisateur set cin='"+cin+"', nom='"+nom+"', prenom='"+prenom+"', mail='"+mail+"', login='"+login+"', password='"+password+"', adresse='"+adresse+"', role='"+role+"' where id="+id);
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
