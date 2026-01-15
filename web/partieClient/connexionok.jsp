<%-- 
    Document   : connexionok
    Created on : 9 août 2019, 15:30:36
    Author     : vatosoa
--%>


<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Connexionok</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        
        <!--<link href="css/bootstrap.min.css" rel="stylesheet">-->
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
        
        
    </head>
    <body>
        
        <%--<div class="header">
  
            <p class="ppetit">Login</p>
         
            
</div>--%>
                <jsp:include page="headeruser.jsp"/>

        
            <img class="fakeimg" src="img/auto.jpg" style="height:300px;">
            
            <div class="card1">
                <div class="row">
                    <div class="column middle">
                        <h2>Louer vos voitures préférées avec des prix <em style="color:brown; font-size: 40px;">CHOC</em></h2>
                    </div>
                    <div class="column side">
                        <p>
                            <%
                                String login = request.getParameter("login");
                                out.println("Bienvenue "+login);
                            %>
                        </p>
                        <a href="deconnection.jsp"><button>Deconnection</button></a>
                    </div>
                </div>
            </div>
            
       <%
        PreparedStatement ps;
        ResultSet rs;
        ps=con.prepareStatement("select * from voiture");
        rs=ps.executeQuery(); 
    
    %>
        
        <div class="card2">
                
                <%
                while(rs.next()){
            %>
                <div class="rightcolumn">
    <div class="card">
      <div class="fakeimg" style="height:200px;"></div>
        <img src="img/5.jpg" width="220px" height="150px" style="position: absolute; left: 150px; margin-top: 20px;">
                        <a href="reserver.jsp?matricule=<%= rs.getString("matricule") %>"><button style="padding: 4px 6px;height: 35px; position: absolute; left: 320px; top: 70%;">Reserver</button></a>

                        <div style="position: absolute; right: 55%; top: 10%; font-size: 11px;">
                            <strong style="font-size: 15px;"><%= rs.getString("marque") %> - <%= rs.getString("modele") %></strong><br/>
                            <strong>Matricule: </strong><%= rs.getString("matricule") %><br/>
                            <strong>Kilometrage: </strong><%= rs.getString("km") %><br/>
                           <strong>Année: </strong><%= rs.getString("annee") %><br/>
                           <strong>Carburant: </strong><%= rs.getString("carburant") %><br/>
                        </div>
                        
                        <div style="position: absolute; right: 20%; top: 10%; font-size: 12px;">
                            <br/><strong>PRIX:</strong><br/>
                           <strong style="font-size: 20px;"><%= rs.getString("prix") %> Ariary</strong><br/>
                           <strong>- frais de Taxe</strong> <br/>
                        </div>
    </div>
                    
    
            <%
                }
            %>
            
        </div>
                <br/>
                 <div class="rightcolumn">
    <div class="card">
      <div class="fakeimg" style="height:200px;"></div>
        <img src="img/5.jpg" alt="Mountains" width="220px" height="150px" style="position: absolute; left: 150px; margin-top: 20px;">
                        <a href="reserver.jsp?matricule..."><button style="padding: 4px 6px;height: 35px; position: absolute; left: 320px; top: 70%;">Reserver</button></a>

                        <div style="position: absolute; right: 55%; top: 10%; font-size: 11px;">
                            <strong style="font-size: 15px;">Nom de la voiture</strong><br/>
                            <strong>Matricule:</strong> blablamahyviuqbo<br/>
                            <strong>Kilometrage:</strong> blabla<br/>
                           <strong>Année:</strong> blabla<br/>
                           <strong>Carburant:</strong> blabla <br/>
                        </div>
                        
                        <div style="position: absolute; right: 20%; top: 10%; font-size: 12px;">
                            <br/><strong>PRIX:</strong><br/>
                           <strong style="font-size: 20px;">45.00 Ariary</strong><br/>
                           <strong>- frais de Taxe</strong> <br/>
                        </div>
    </div>
                    
    
            
            
        </div></div>
    
                
                <jsp:include page="footeruser.jsp"/>
              
    </body>
</html>


<%
    //connection a la bd
        
        
        
        // comment faire pour enregistrer une variable de type int
        
        
        //comment faire pour le variable de type int 
        //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
        
        login=request.getParameter("LOGIN");
        if(  login!=null ) {
            ps=con.prepareStatement("select login from utilisateur");
            ps.executeUpdate();
            response.sendRedirect("connexionok.jsp");
        }
%>