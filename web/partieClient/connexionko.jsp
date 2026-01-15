<%-- 
    Document   : connexionko
    Created on : 30 août 2019, 22:49:13
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Connexionko</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
    </head>
    <body>
                <jsp:include page="headeruser.jsp"/>

        
            <img class="fakeimg" src="img/2.jpg" style="height:300px;">
            
            
            <div class="card2">
            <div class="row">
  <div class="column_two">
      
      <center><p style="color: brown; font-size: 30px;">Se connecter</p> </center>
      <center>
          <form method="POST" action="Login">
              <input type="text" name="LOGIN" value="" placeholder="Nom d'utilisateur" style="height: 40px;
            width: 55%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;"/>
              <input type="password" name="PASSWORD" value="" placeholder="Mot de passe" style="height: 40px;
            width: 55%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;">
              <br/>
              <input type="submit" value="Se connecter" style="
  background-color: brown;
  color: white;
  padding: 12px 20px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  float: right;
  position: absolute;
  left: 375px;
            "/>
              
            </form>
          <div class="alert" style="
  padding: 20px;
  background-color: brown;
  color: white;">
              <span class="closebtn" onclick="this.parentElement.style.display='none';" >&times;</span>
  
              <style>
                  
.closebtn {
  margin-left: 15px;
  color: white;
  font-weight: bold;
  float: right;
  font-size: 22px;
  line-height: 20px;
  cursor: pointer;
  transition: 0.3s;
}

.closebtn:hover {
  color: black;
}
              </style>
  
  <strong>Connexion échouée! Utilisateur ou Mot De Passe Invalide.</strong>
  <p>Pour continuer, cliquez sur le bouton x.</p>
          </div>
      </center>
  </div>
  
  <div class="column_two">
      
      <center><p style="color: brown; font-size: 30px;">S'inscrire</p> </center>
      <form action="" method="POST">
          <center>
          <input type="text" name="CIN" placeholder="Numéro de CIN" style="height: 40px;
            width: 55%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;">
          
          <input type="text" name="NOM" placeholder="Nom" style="height: 40px;
            width: 55%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;">
          
          <input type="text" name="PRENOM" placeholder="Prénom" style="height: 40px;
            width: 55%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;">
          
          <input type="email" name="MAIL" placeholder="Email" style="height: 40px;
            width: 55%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;">
          
          <input type="text" name="LOGIN" placeholder="Nom d'utilisateur" style="height: 40px;
            width: 55%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;" >
          
          <input type="password" name="PASSWORD" placeholder="Mot de passe" style="height: 40px;
            width: 55%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;" >
          
          <input type="text" name="ADRESSE" placeholder="Ville" style="height: 40px;
            width: 55%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;">
          
          <input type="text" name="ROLE" placeholder="user" style="height: 40px;
            width: 55%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;">
          
          
             
          <br/>
          <input type="submit" value="S'inscrire" style="
  background-color: brown;
  color: white;
  padding: 12px 20px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  float: right;
  position: absolute;
  right: 185px;"/>
          </center>
          
      </form>
      
      
  </div>
  
  
</div> 
            </div>
            
            
     
                <jsp:include page="footeruser.jsp"/>

    </body>
</html>
<%        
        PreparedStatement ps;
        
        
        // comment faire pour enregistrer une variable de type int
        
        String cin;
        String nom, prenom, mail, login, password, adresse, role;
        
        //comment faire pour le variable de type int 
        //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
        cin = request.getParameter("CIN");
        nom = request.getParameter("NOM");
        prenom=request.getParameter("PRENOM");
        mail=request.getParameter("MAIL");
        login=request.getParameter("LOGIN");
        password=request.getParameter("PASSWORD");
        adresse=request.getParameter("ADRESSE");
        role= request.getParameter("ROLE");
        if( cin!=null && nom!=null && prenom!= null && mail!=null && login!=null && password!=null && adresse!=null && role!=null) {
            ps=con.prepareStatement("insert into utilisateur(cin, nom, prenom, mail, login, password, adresse, role)values('"+cin+"','"+nom+"','"+prenom+"','"+mail+"','"+login+"','"+password+"','"+adresse+"','"+role+"')");
            ps.executeUpdate();
            response.sendRedirect("connexionok.jsp");
        }
%>