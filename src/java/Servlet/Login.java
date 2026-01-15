
package Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.sql.DriverManager;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class Login extends HttpServlet {

    public Login() {
        super();
    }
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            
            String _login = request.getParameter("LOGIN");
            String _password = request.getParameter("PASSWORD");
            
            try {
                if(_login != null) {
                    Class.forName("com.mysql.jdbc.Driver").newInstance();
                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestionLocationVoiture?zeroDateTimeBehavior=convertToNull","root","password");
                    String Query = "select * from utilisateur where login=? and password=?";
                    
                    PreparedStatement ps = con.prepareStatement(Query);
                    ps.setString(1, _login);
                    ps.setString(2, _password);
                    
                    ResultSet rs = ps.executeQuery();
                    
                    if(rs.next()) {
                        response.sendRedirect("connexionok.jsp?login="+rs.getString("login"));
                        //response.sendRedirect("connexionok.jsp");
                    } 
                    else {
                        response.sendRedirect("connexionko.jsp");
                    }
                }
            
            } catch(Exception e) {
                out.println("Exception: "+e.getMessage());
            }
        }
    }

   
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    

}
