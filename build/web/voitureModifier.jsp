<%-- 
    Document   : voitureModifier
    Created on : 29 août 2019, 07:38:03
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Modification Voiture</title>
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
        ResultSet rs;
        int id = Integer.parseInt(request.getParameter("id"));
        ps=con.prepareStatement("select * from voiture where id="+id);
        rs=ps.executeQuery(); 
        while(rs.next()) { 
        %>
    
        <%--LISTE DES DONNEES POUR LA MODIFICATION--%>
        <div class="container">
            <center><h1>Modification De Voiture</h1></center>
            <hr>
            <form action="" method="post" class="form-control" style="position: absolute;left: 30%;width: 600px; height: 580px">
                ID:
                <input type="text" readOnly="" class="form-control" value="<%= rs.getInt("id")%>" />
                Voiture:
                <input type="text" name="MATRICULE" class="form-control" value="<%= rs.getString("matricule")%>" autocomplete="off"/>
                Marque:
                <input type="text" name="MARQUE" class="form-control" value="<%= rs.getString("marque")%>" autocomplete="off"/>
                Modèle:
                <input type="text" name="MODELE" class="form-control" value="<%= rs.getString("modele")%>" autocomplete="off"/>
                Kilomètrage:
                <input type="text" name="KM" class="form-control" value="<%= rs.getString("km")%>" autocomplete="off"/>
                Année:
                <input type="date" name="ANNEE" class="form-control" value="<%= rs.getString("annee")%>" autocomplete="off"/>
                Carburant:
                <input type="text" name="CARBURANT" class="form-control" value="<%= rs.getString("carburant")%>" autocomplete="off"/>
                Prix:
                <input type="text" name="PRIX" class="form-control" value="<%= rs.getString("prix")%>" autocomplete="off"/>
                
                <br/><br/>
                <input type="submit" value="Enregistrer" class="btn btn-primary btn-lg" />
                <a href="voiture-gestion.jsp" >Annuler</a>
                
            </form>        
        </div>
    
        <%
            }
        %>
    </body>
</html>

<%--CODE POUR LA MODIFICATION--%>
<%
// comment faire pour enregistrer une variable de type int
//variable qui doit être int 
String matricule, km, prix;
//variable string
String marque, modele, annee, carburant;

//comment faire pour le variable de type int 
//cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
matricule = request.getParameter("MATRICULE");
marque = request.getParameter("MARQUE");
modele = request.getParameter("MODELE");
km = request.getParameter("KM");
annee =request.getParameter("ANNEE");
carburant =request.getParameter("CARBURANT");
prix =request.getParameter("PRIX");
if( matricule!=null && marque!=null && modele!= null && km!=null && annee!=null && carburant!=null && prix!=null ) {            
    ps=con.prepareStatement("update voiture set matricule='"+matricule+"', marque='"+marque+"', modele='"+modele+"', km='"+km+"', annee='"+annee+"', carburant='"+carburant+"', prix='"+prix+"' where id="+id);
    ps.executeUpdate();
    response.sendRedirect("voiture-gestion.jsp");
}
%>