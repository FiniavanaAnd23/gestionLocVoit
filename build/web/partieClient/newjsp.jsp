<%-- 
    Document   : aaccueil
    Created on : 13 août 2019, 04:44:42
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <title>Accueil Admin</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        
        <!--<link href="css/bootstrap.min.css" rel="stylesheet">-->
        <link href="css/bootstrap.min.css" rel="stylesheet" type="text/css" />
        <link rel="stylesheet" href="css/style.css" type="text/css" />
        
        
    </head>
    <body>
        <%--
        <div class="header">
  
            <p class="ppetit">Login</p>
         
            
</div>
        --%>
<ul>
            <li><a href="contact.jsp">Contact</a></li>
            <li><a href="location.jsp">Location</a></li>
            <li><a href="voiture-gestion.jsp">Gestion Voitures</a></li>
            <li class="location">
                <a <%--href="javascript:void(0)"--%> href="client-gestion.jsp" class="locationbtn">Gestion Clients</a>
                <%--<div class="location-content">
                    <a href='#'>Véhicules léger</a>
                    <a href='#'>Véhicules lourd</a>
                    <a href='#'>Voitures de luxe</a>
                </div>--%>
            </li>
            <li><a class="" href="aaccueil.jsp">Accueil</a></li>
            
        </ul>        
            <img class="fakeimg" src="img/4.jpg" style="height:300px;">
            
  
            <div class="card1">
                    <div class="">
                        <center>
                        <h2>Application pour la gestion de location des voitures</h2>
                    
                        <p style="font-size: 18px;">
                           Interface pour administrateur
                        </p>
                        </center>
                </div>
            </div>
            <hr/>
    
            

<%
        Connection con;
        String url="jdbc:mysql://localhost:3306/gestionLocationVoiture?zeroDateTimeBehavior=convertToNull";
        String Driver="com.mysql.jdbc.Driver";
        String user="root";
        String clave="password";
        
        Class.forName(Driver);
        con = DriverManager.getConnection(url,user,clave);

        PreparedStatement ps;
        ResultSet rs;
        ps=con.prepareStatement("select * from location");
        rs=ps.executeQuery(); 
    
    %>
    
    <br><br/>
    
    <div class="container" style="width:100%; padding: 50px;">
        <h1>Table Location</h1>
        <br/>
        <h3>Liste Des Locataires</h3>
        <hr>
        
        
        <br><br>
         
        <table class="table table-bordered">
            <tr>
                <th class="text-center">Voiture</th>
                <th class="text-center">Locataire</th>
                <th class="text-center">Date Location</th>
                <th class="text-center">Loyer Journalier</th>
                <th class="text-center">Nombre de jours</th>
                <th class="text-center">Montant</th>
            </tr>
            <%
                while(rs.next()){
            %>
            
            
            <tr>
                <td class="text-center"><%= rs.getString("matricule")%></td>
                <td class="text-center"><%= rs.getString("iduser")%></td>
                <td class="text-center"><%= rs.getString("date")%></td>
                <td class="text-center"><%= rs.getInt("prix")%></td>
                <td class="text-center"><%= rs.getInt("nbj")%></td>
                <td class="text-center"><% out.println(" prix * nbj " );%></td>
            </tr>
            <% } %>
        </table>
        
        <br/><br/><br/>
        <h3>Effectif Et Montant Total Des Locations Par Voitures</h3>
        <hr>
        
        
        <br><br>
         
        <table class="table table-bordered">
            <tr>
                <th class="text-center">Voiture</th>
                <th class="text-center">Effectif</th>
                <th class="text-center">Total</th>
            </tr>
            <%
                ps=con.prepareStatement("select * from location");
                rs=ps.executeQuery(); 
                while(rs.next()){
            %>
            
            
            <tr>
                <td class="text-center"><%= rs.getString("matricule")%></td>
                <td class="text-center"><% out.println(" Somme de Client" );%></td>
                <td class="text-center"><% out.println(" Somme de location " );%></td>
            </tr>
            <% } %>
        </table>
        
        
    </div>
        
        <hr>


<div class="" style="width:100%; padding: 50px;">
    <div class="row">
        <div class="column_three">
            <h1 class="text-center">Nos Services</h1>
            <p class="text-center">Voitures haut de gammes</p><hr/>
            <p class="text-center">Location avec conducteur</p><hr/>
            <p class="text-center">Location longue durée</p><hr/>
            <p class="text-center">Location partout à Madagascar</p>
        </div>
        <div class="column_three">
            <h1 class="text-center">Fiaratech</h1>
            <p>Découvrir Madagascar avec une voiture de location est chose facile, et même si le pays est grand, on peut atteindre les 4 coins en quelques moments. Fiaratech vous offre les tarifs les plus bas de marché. Nous vous proposons un parc automobile varié partout un univers</p>
        </div>
        <div class="column_three">
            <h1 class="text-center" >Contact Form</h1>
            <h6 class="text-center">Reste toujours avec nous!</h6>
            <p>JEE Design</p>
            <p>ENI Fianarantsoa</p>
            <p>Phone: 2658897/64784187541/64875487</p>
            <p>Copyright ¢2014 <em style="color:brown">JEE Design</em></p>
            <p>All Request Reserved</p>
        </div>
    </div>
</div>

    </body>
</html>
