<%-- 
    Document   : voitureSupprimer
    Created on : 29 août 2019, 07:38:31
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Suppression Voitures</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <!--<link href="css/bootstrap.min.css" rel="stylesheet">-->
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
    </head>
    <body>
        
        <%  
        PreparedStatement ps;
        int id = Integer.parseInt(request.getParameter("id"));
        ps=con.prepareStatement("delete from voiture where id="+id);
        ps.executeUpdate();
        response.sendRedirect("voiture-gestion.jsp");
        %>

    </body>
</html>
