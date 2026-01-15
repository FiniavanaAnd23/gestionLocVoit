package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class testt_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("<!DOCTYPE html>\n");
      out.write("<!--\n");
      out.write("To change this license header, choose License Headers in Project Properties.\n");
      out.write("To change this template file, choose Tools | Templates\n");
      out.write("and open the template in the editor.\n");
      out.write("-->\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <title>TODO supply a title</title>\n");
      out.write("        <meta charset=\"UTF-8\">\n");
      out.write("        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("        <link href=\"css/bootstrap.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <link href=\"css/bootstrap.min.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("        <script src=\"js/jquery.js\" type=\"text/javascript\"></script>\n");
      out.write("        <script src=\"js/jquery-3.4.1.min.js\" type=\"text/javascript\"></script>\n");
      out.write("        <script src=\"js/bootstrap.min.js\" type=\"text/javascript\"></script>\n");
      out.write("        <script src=\"js/bootstrap.js\" type=\"text/javascript\"></script>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("<div class=\"container\" style=\"width: 100%;margin-top: -20px;padding: 50px;\">\n");
      out.write("            <h1>Liste des Clients</h1>\n");
      out.write("            <div style=\"float: right;margin-top:-5%;left: 30%; \" >\n");
      out.write("                <div class=\"\">\n");
      out.write("                    <form name=\"GestionLocationVOITURE\" action=\"/GestionLocationVOITURE/pdfclient\">\n");
      out.write("                        <div class=\"\">\n");
      out.write("                            <div class=\"\">\n");
      out.write("                                <button type=\"submit\" value=\"PDF\" name=\"btnver\" class=\"btn btn-dark btn-lg\">PDF</button>\n");
      out.write("                            </div>\n");
      out.write("                        </div>\n");
      out.write("                    </form>\n");
      out.write("                </div>\n");
      out.write("            </div>\n");
      out.write("            <hr>\n");
      out.write("<div id=\"html\">\n");
      out.write("<button data-toggle=\"modal\" data-backdrop=\"false\" href=\"#formulaire\" class=\"btn btn-primary btn-lg btn-block\" style=\"width: 100px;\">Ajouter</button>\n");
      out.write(" </div>\n");
      out.write("\n");
      out.write(" \n");
      out.write("              \n");
      out.write(" <!--debut Modal ajout bootstrap-->\n");
      out.write("<div class=\"col-md-6 col-xs-12 col-md-offset-3\">\n");
      out.write("  <div class=\"modal fade\" id=\"formulaire\">\n");
      out.write("    <div class=\"modal-dialog\">\n");
      out.write("      <div class=\"modal-content\">\n");
      out.write("        <div class=\"modal-header\">\n");
      out.write("          <button type=\"button\" class=\"close\" data-dismiss=\"modal\" style=\"color: red;\">x</button>\n");
      out.write("          <h4 class=\"modal-title\">Ajouter</h4>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"modal-body\">\n");
      out.write("          <form action=\"../../Controleurs/ClientControleur/ajoutClient.php\" name=\"f\" id=\"modalForm\" method=\"post\" onsubmit=\" return verifForm(this)\">\n");
      out.write("            <div class=\"form-group\">\n");
      out.write("\n");
      out.write("              <label for=\"\" class=\"control-label\">CODE CLIENT :</label>\n");
      out.write("              <div class=\"input-group\" >\n");
      out.write("                <input style=\"text-transform: uppercase;\" value=\"CL\" type=\"text\" name=\"codecli\" class=\"form-control \" required=\"\" onblur=\"IsExisteDeja(this)\" placeholder=\"codecli\">\n");
      out.write("              </div>\n");
      out.write("\n");
      out.write("              <label for=\"\" class=\"control-label\"> NOM CLIENT :</label>\n");
      out.write("               <div class=\"input-group\">\n");
      out.write("                  <input type=\"text\" required=\"\" name=\"nomcli\" value=\"\" class=\"form-control\" placeholder=\"nomcli\">\n");
      out.write("              </div>\n");
      out.write("\n");
      out.write("              <label for=\"\" class=\"control-label\">ADRESSE CLIENT :</label>\n");
      out.write("              <div class=\"input-group\">\n");
      out.write("                <input type=\"text\" required=\"\" name=\"adressecli\" value=\"\" class=\"form-control\" placeholder=\"adressecli\" >\n");
      out.write("              </div>\n");
      out.write("\n");
      out.write("              <div class=\"form-group\">\n");
      out.write("                <button type=\"submit\" class=\"btn btn-success\" onclick=\"verifCode(this)\" style=\"margin-top: 10px;\">AJOUTER</button>\n");
      out.write("              </div>\n");
      out.write("            </div>\n");
      out.write("          </form>\n");
      out.write("        </div>\n");
      out.write("        <div class=\"modal-footer\">\n");
      out.write("          <button class=\"btn btn-danger\" data-dismiss=\"modal\">Annuler</button>\n");
      out.write("        </div>\n");
      out.write("      </div>\n");
      out.write("    </div>\n");
      out.write("  </div>\n");
      out.write("</div>\n");
      out.write("<!--fin modal-->\n");
      out.write("     <script type=\"text/javascript\">\n");
      out.write("   \n");
      out.write("\n");
      out.write("        $(\"modalForm\").submit(function(e) {\n");
      out.write("        e.preventDefault();\n");
      out.write("        var $modalForm = $(this);\n");
      out.write("        $.post($modalForm.attr(\"action\"), $modalForm.serialize())\n");
      out.write("            .done(function(data) {\n");
      out.write("                $(\"#html\").html(data);\n");
      out.write("                $(\"#formulaire\").modal(\"hide\");\n");
      out.write("                $(\"table\").load('' ,function () {\n");
      out.write("              });\n");
      out.write("            })\n");
      out.write("          });\n");
      out.write("        });\n");
      out.write("     </script>\n");
      out.write("     <script type=\"text/javascript\">\n");
      out.write("       $(\"#modalForm\").validate({\n");
      out.write("                  rules: {\n");
      out.write("                    codecli : {\n");
      out.write("                      required : true;\n");
      out.write("                    },\n");
      out.write("                    nomcli : {\n");
      out.write("                      required : true;\n");
      out.write("                    },\n");
      out.write("                    adressecli : {\n");
      out.write("                        required :true;\n");
      out.write("                    }\n");
      out.write("          },\n");
      out.write("        });\n");
      out.write("     </script>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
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
