<%-- 
    Document   : locationModifier
    Created on : 29 août 2019, 09:31:20
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Modification Location</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <!--<link href="css/bootstrap.min.css" rel="stylesheet">-->
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
    </head>
    <body>

        <%
        // initialisation des variables
        PreparedStatement ps;
        ResultSet rs;
        int id = Integer.parseInt(request.getParameter("id"));
        ps=con.prepareStatement("select * from location where id="+id);
        rs=ps.executeQuery(); 
        while(rs.next()) { 
        %>

        <%--LISTAGE DES DONNEES POUR LA MODIFICATION--%>           
        <div class="container">
            <center><h1>Modification De Location</h1></center>
            <hr>
            <form action="" method="post" class="form-control" style="position: absolute; left: 30%;width: 600px; height: 580px">
                ID:
                <input type="text" readOnly="" class="form-control" value="<%= rs.getInt("id")%>" />
                Voiture :
                <input type="text" name="MATRICULE" class="form-control" value="<%= rs.getString("matricule")%>" autocomplete="off"/>
                Client :
                <input type="text" name="IDUSER" class="form-control" value="<%= rs.getString("iduser")%>" autocomplete="off"/>
                Nombre de jours :
                <input type="text" name="NBJ" class="form-control" value="<%= rs.getString("nbj")%>" autocomplete="off"/>
                Prix :
                <input type="text" name="PRIX" class="form-control" value="<%= rs.getString("prix")%>" autocomplete="off"/>
                Date :
                <input type="date" name="DATE" class="form-control" value="<%= rs.getString("date")%>" autocomplete="off"/>
                Lieu De Depart :
                <input type="text" name="LIEUDEPART" class="form-control" value="<%= rs.getString("lieuDepart")%>" autocomplete="off"/>
                Lieu D'Arrivé :
                <input type="text" name="LIEUARRIVE" class="form-control" value="<%= rs.getString("lieuArrive")%>" autocomplete="off"/>
                <br/>
                <input type="submit" value="Enregistrer" class="btn btn-primary btn-lg" />
                <a href="location.jsp" >Annuler</a>
                
            </form>        
        </div>
        <%
            }
        %>
    </body>
</html>

<%--CODE JAVA POUR LA MODIFICATION--%>       
<%      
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
    ps=con.prepareStatement("update location set matricule='"+matricule+"', iduser='"+iduser+"', nbj='"+nbj+"', prix='"+prix+"',date='"+date+"', lieuDepart='"+lieuDepart+"', lieuArrive='"+lieuArrive+"' where id="+id);
    ps.executeUpdate();
    response.sendRedirect("location.jsp");
}
%>