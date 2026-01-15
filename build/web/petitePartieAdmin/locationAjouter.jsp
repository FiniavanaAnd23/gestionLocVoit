<%-- 
    Document   : locationAjouter
    Created on : 29 août 2019, 06:13:22
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Ajout Location</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        
        <!--<link href="css/bootstrap.min.css" rel="stylesheet">-->
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
        
    </head>
    <body>
        
        <div class="container">
            <center><h1>Ajouter Location</h1></center>
            <hr>
            <form action="" method="post" class="form-control" style="position: absolute;left: 30%;width: 500px; height: 550px">
                Voiture :
                <input type="text" name="MATRICULE" class="form-control" value="Voiture" autocomplete="off"/>
                Num Client :
                <input type="text" name="IDUSER" class="form-control" autocomplete="off" />
                Nombre de jours :
                <input type="text" name="NBJ" class="form-control" autocomplete="off"/>
                Prix :
                <input type="text" name="PRIX" class="form-control" autocomplete="off"/>
                Date :
                <input type="date" name="DATE" class="form-control" autocomplete="off"/>
                Lieu De Depart :
                <input type="text" name="LIEUDEPART" class="form-control" autocomplete="off" />
                Lieu D'Arrivé :
                <input type="text" name="LIEUARRIVE" class="form-control" autocomplete="off"/>
                
                <br/><br/>
                <input type="submit" value="Enregistrer" class="btn btn-primary btn-lg" />
                <a href="location.jsp">Annuler</a>
                
            </form>
        
        
    
        

<%        
        PreparedStatement ps;
        try{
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
        } 
        
        catch(Exception e) {
           
        out.println("<p style='position:relative;float:right;right:-70px;margin-top:8%;color:red'>ERREUR DANS UN CHAMP OU CHAMP VIDE!</p>"); 
}%>

</div>

        
        
    </body>
</html>