<%-- 
    Document   : voitureAjouter
    Created on : 29 août 2019, 07:37:48
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Ajout de Voiture</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        
        <!--<link href="css/bootstrap.min.css" rel="stylesheet">-->
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
        
    </head>
    <body>
        
        <div class="container">
            <center><h1>Ajout De Voiture</h1></center>
            <hr>
            <form action="" method="post" class="form-control" style="position: absolute; left: 30%;width: 500px; height: 535px">
                Voiture:
                <input type="text" name="MATRICULE" class="form-control" autocomplete="off" value="Voiture"/>
                Marque:
                <input type="text" name="MARQUE" class="form-control" autocomplete="off"/>
                Modèle:
                <input type="text" name="MODELE" class="form-control" autocomplete="off"/>
                Kilomètrage:
                <input type="text" name="KM" class="form-control" autocomplete="off"/>
                Année:
                <input type="date" name="ANNEE" class="form-control" autocomplete="off"/>
                Carburant:
                <input type="text" name="CARBURANT" class="form-control" autocomplete="off" />
                Prix:
                <input type="text" name="PRIX" class="form-control" autocomplete="off" />
                
                <br/><br/>
                <input type="submit" value="Enregistrer" class="btn btn-primary btn-lg" />
                <a href="voiture-gestion.jsp">Annuler</a>
                
            </form>
        
        
    
        </div>
    </body>
</html>

<%
        PreparedStatement ps;
        
        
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
       try {
        if( matricule!=null && marque!=null && modele!= null && km!=null && annee!=null && carburant!=null && prix!=null) {
            ps=con.prepareStatement("insert into voiture(matricule, marque, modele, km, annee, carburant, prix)values('"+matricule+"','"+marque+"','"+modele+"','"+km+"','"+annee+"','"+carburant+"','"+prix+"')");
            ps.executeUpdate();
            response.sendRedirect("voiture-gestion.jsp");
        }
        } catch(Exception e) {
        out.println("<p style='position:relative;float:right;right:50px;margin-top:8%;color:red'>ERREUR DANS UN CHAMP OU CHAMP VIDE!</p>");                
        }
%>