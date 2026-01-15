package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class headeradmin_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html");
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
      out.write("<p style=\"position: sticky; float:left; margin: 16px 36px;\">LOGO</p>\n");
      out.write("<ul style=\"list-style: none; text-decoration: none\">\n");
      out.write("    <!--<li style=\"list-style: none;\"><a href=\"histogramme.jsp\" style=\"text-decoration: none\">Histogramme</a></li>-->\n");
      out.write("    <li style=\"list-style: none;\"><a href=\"location.jsp\" style=\"text-decoration: none\">Location</a></li>\n");
      out.write("    <li style=\"list-style: none\"><a href=\"voiture-gestion.jsp\" style=\"text-decoration: none\">Gestion Voitures</a></li>\n");
      out.write("    <li class=\"location\" style=\"list-style: none\">\n");
      out.write("                <a ");
      out.write("style=\"text-decoration: none\" href=\"client-gestion.jsp\" class=\"locationbtn\">Gestion Clients</a>\n");
      out.write("                ");
      out.write("\n");
      out.write("            </li>\n");
      out.write("            <li style=\"list-style: none\"><a class=\"\" href=\"aaccueil.jsp\" style=\"text-decoration: none\">Accueil</a></li>\n");
      out.write("            \n");
      out.write("        </ul>\n");
      out.write("\n");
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
