<%-- 
    Document   : clientAjouter
    Created on : 28 août 2019, 13:22:04
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Ajout Clients</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        
        <!--<link href="css/bootstrap.min.css" rel="stylesheet">-->
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
        
    </head>
    <body>
        
        <div class="container">
            <center><h1>Ajout Du Client</h1></center>
            <hr>
            
            <form action="" method="post" class="form-control" style="position: absolute;left: 30%;width: 500px; height: 470px">
                Nom:
                <input type="text" name="NOM" class="form-control" autocomplete="off" />
                Prénom:
                <input type="text" name="PRENOM" class="form-control" autocomplete="off" />
                Email:
                <input type="email" name="MAIL" class="form-control" autocomplete="off" />
                Nom d'utilisateur:
                <input type="text" name="LOGIN" class="form-control" autocomplete="off" />
                Mot de passe:
                <input type="password" name="PASSWORD" class="form-control" autocomplete="off" />
                Adresse:
                <input type="text" name="ADRESSE" class="form-control" autocomplete="off"/>
                
                <br/><br/>
                <input type="submit" value="Enregistrer" class="btn btn-primary btn-lg" />
                <a href="client-gestion.jsp">Annuler</a>
                
            </form>
        
        
    
        </div>
    </body>
</html>

<%
        PreparedStatement ps;
        
        try{
        // comment faire pour enregistrer une variable de type int
        
        String nom, prenom, mail, login, password, adresse;
        
        //comment faire pour le variable de type int 
        //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
        nom = request.getParameter("NOM");
        prenom=request.getParameter("PRENOM");
        mail=request.getParameter("MAIL");
        login=request.getParameter("LOGIN");
        password=request.getParameter("PASSWORD");
        adresse=request.getParameter("ADRESSE");
        
        if(nom!=null && prenom!=null && mail!=null && login!=null && password!=null && adresse!=null) {
            ps=con.prepareStatement("insert into utilisateur(nom, prenom, mail, login, password, adresse)values('"+nom+"','"+prenom+"','"+mail+"','"+login+"','"+password+"','"+adresse+"')");
            ps.executeUpdate();
            response.sendRedirect("client-gestion.jsp");
        }
        } catch(Exception e) {
        out.println("<p style='position:relative;float:right;right:-70px;margin-top:8%;color:red'>ERREUR DANS UN CHAMP. CHAMP VIDE!</p>");        
        }
%>