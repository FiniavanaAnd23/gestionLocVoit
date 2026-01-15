<%-- 
    Document   : reserver
    Created on : 12 août 2019, 12:48:36
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Reserver</title>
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

                        <div class="card-center">
                            <div class="card-center-title">
                                <center>
                                    <p style="padding-top: 20px; color: white; font-size: 20px; ">Renault Clio</p>
                                    <p style="font-size: 25px; padding-bottom: 20px; color: white; ">60.0TND</p>
                                </center>
                            </div>
                            <div class="card-center-body">
                                <img src="img/2.jpg" height="150px" width="200px" />
                                <p><strong>DATE :</strong></p>
                                <input type="text" name="" style="height: 40px;
            width: 100%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;" />
                                <p><strong>NOMBRE DE JOURS :</strong></p>
                                <input type="text" name="" style="height: 40px;
            width: 100%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;"/>
                                <p><strong>PRIX :</strong></p>
                                <input type="text" name="" style="height: 40px;
            width: 100%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;"/>
                                <p><strong>LIEU DE DEPART :</strong></p>
                                <input type="text" name="" style="height: 40px;
            width: 100%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;"/>
                                <p><strong>LIEU DE DEPOT :</strong></p>
                                <input type="text" name="" style="height: 40px;
            width: 100%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;"/>
                                <br/>
                                <input type="submit" value="CONFIRMER LOCATION" name="" style="
  background-color: brown;
  color: white;
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  float: right;"/>
                                
                            </div>
                        </div>
                        
                <jsp:include page="footeruser.jsp"/>

    </body>
</html>

<%        
        PreparedStatement ps;
        
        String matricule, iduser, nbj, prix;
        String date, lieuDepart, lieuArrive;
        
        //comment faire pour le variable de type int 
        //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
        matricule = request.getParameter("MATRICULE");
        iduser=request.getParameter("IDUSER");
        nbj=request.getParameter("NBJ");
        prix=request.getParameter("PRIX");
        date=request.getParameter("DATE");
        lieuDepart=request.getParameter("LIEUDEPART");
        lieuArrive= request.getParameter("LIEUARRIVE");
        if( matricule!=null && iduser!= null && nbj!=null && prix!=null && date!=null && lieuDepart!=null && lieuArrive!=null) {
            ps=con.prepareStatement("insert into location(matricule, iduser, nbj, prix, date, lieuDepart, lieuArrive)values('"+matricule+"','"+iduser+"','"+nbj+"','"+prix+"','"+date+"','"+lieuDepart+"','"+lieuArrive+"')");
            ps.executeUpdate();
            response.sendRedirect("location.jsp");
        }
%>