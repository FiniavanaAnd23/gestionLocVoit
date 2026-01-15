<%-- 
    Document   : clientModifier
    Created on : 28 août 2019, 13:32:54
    Author     : vatosoa
--%>


<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Modification Clients</title><meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">        
        <!--<link href="css/bootstrap.min.css" rel="stylesheet">-->
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
    </head>
    <body>

        <%
        // initialisation des variables et afficher l'utilisateur et qui dépend de l'id cliqué
        PreparedStatement ps;
        ResultSet rs;
        int id = Integer.parseInt(request.getParameter("id"));
        ps=con.prepareStatement("select * from utilisateur where id="+id);
        rs=ps.executeQuery(); 
        while(rs.next()) {
        %>

        <%--LISTE DES DONNEES QUI VA ETRE MODIFIER--%>
        <div class="container">
            <center><h1>Modification Du Client</h1></center>
            <hr>
            <form action="" method="post" class="form-control" style="position:absolute; left: 30%;width: 600px; height: 510px">
                ID:
                <input type="text" readonly="readonly" class="form-control" value="<%= rs.getInt("id")%>" />
                Nom:
                <input type="text" name="NOM" class="form-control" value="<%= rs.getString("nom")%>" autocomplete="off"/>
                Prénom:
                <input type="text" name="PRENOM" class="form-control" value="<%= rs.getString("prenom")%>" autocomplete="off"/>
                Email:
                <input type="email" name="MAIL" class="form-control" value="<%= rs.getString("mail")%>" autocomplete="off"/>
                Nom d'utilisateur:
                <input type="text" name="LOGIN" class="form-control" value="<%= rs.getString("login")%>" autocomplete="off"/>
                Mot de passe:
                <input type="password" name="PASSWORD" class="form-control" value="<%= rs.getString("password")%>" autocomplete="off" />
                Adresse:
                <input type="text" name="ADRESSE" class="form-control" value="<%= rs.getString("adresse")%>" autocomplete="off"/>
                <br/>
                <input style="" type="submit" value="Enregistrer" class="btn btn-primary btn-lg" />
                <a href="client-gestion.jsp" >Annuler</a>
                
            </form>        
        </div>
    
        <%
            }
        %>
        
    </body>
</html>

<%--CODE JAVA POUR LA MODIFICATION--%>
<%
try{        
    String nom, prenom, mail, login, password, adresse;
    //comment faire pour le variable de type int 
    //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
    nom = request.getParameter("NOM");
    prenom=request.getParameter("PRENOM");
    mail=request.getParameter("MAIL");
    login=request.getParameter("LOGIN");
    password=request.getParameter("PASSWORD");
    adresse=request.getParameter("ADRESSE");

    if(nom!=null && prenom!= null && mail!=null && login!=null && password!=null && adresse!=null) {
        ps=con.prepareStatement("update utilisateur set nom='"+nom+"', prenom='"+prenom+"', mail='"+mail+"', login='"+login+"', password='"+password+"', adresse='"+adresse+"' where id="+id);
        ps.executeUpdate();
        response.sendRedirect("client-gestion.jsp");
    }
} catch(Exception e) {
    out.println("<p style='position:relative;float:right;right:50px;margin-top:8%;color:red'>ERREUR DANS UN CHAMP. CHAMP VIDE!</p>");                
}
%>