<%-- 
    Document   : contact
    Created on : 11 août 2019, 10:00:36
    Author     : vatosoa
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Contact</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
    </head>
    <body>
                <jsp:include page="headeruser.jsp"/>

        
            <img class="fakeimg" src="img/15.jpg" style="height:300px;">
            
            <div style="position: absolute; top: 40%; color: white; margin-left: 20px;">
                <h1>Contactez-nous</h1>
                <p style="">Local : Ecole National d'Informatique Fianarantsoa</p>
            </div>
            
            <div class="card2">
                <h2 style="color: brown">Comment nous trouver sur la carte? </h2><br/>
                <img src="img/map.jpg" height="400px" width="100%" style="margin: 0; margin-left: 0;padding: 0;"/>
            </div>
            
            
            
             <div class="card2">
            <div class="row">
                <div class="column_two">
      <p style="color: brown; font-size: 30px;">CONTACT INFORMATION</p> 
      <div>
        <p><strong>Adresse : </strong>Fiaratech</p>
        <p style="position: relative; margin-left: 12%;">ENI Fianarantsoa</p>
        <p style="position: relative; margin-left: 12%;">MADAGASCAR</p>
      </div>
      <div style="position: relative;top: 10px;">
          <p><strong>Téléphone : </strong> 0320122200/0325689478/0321546878</p>
      </div>
      <div style="position: relative;top: 10px;">
          <p><strong>Email : </strong> contact@fiaratech.com</p>
      </div>
      <div style="position: relative;top: 10px;">
          <p><strong>Site Web : </strong> www.fiaratech.com</p>
      </div>
      <br/><br/>
      <div>
            <p style="color: brown; font-size: 30px;">Horaires de travail</p> 
            <div class="row">
                <div class="column">
                    <center>
                        <p><strong>Service clients</strong></p>
                        <p style="font-size: 12px;">Lundi: 8:00 - 17:00</p>
          <p style="font-size: 12px;">Mardi: 8:00 - 21:00</p>
          <p style="font-size: 12px;">Mercredi: 8:00 - 17:00 </p>
          <p style="font-size: 12px;">Jeudi: 8:00 - 21:00</p>
          <p style="font-size: 12px;">Vendredi: 8:00 - 18:00 </p>
          <p style="font-size: 12px;">Samedi: 9:00 - 17:00</p>
          <p style="font-size: 12px;">Dimanche: Fermé </p>
                    </center>
                </div>
                <div class="column">
                    <center>
                        <p><strong>Service Location/Résérvation</strong></p>
                    <p style="font-size: 12px;">Lundi: 8:00 - 17:00</p>
          <p style="font-size: 12px;">Mardi: 8:00 - 21:00</p>
          <p style="font-size: 12px;">Mercredi: 8:00 - 17:00 </p>
          <p style="font-size: 12px;">Jeudi: 8:00 - 21:00</p>
          <p style="font-size: 12px;">Vendredi: 8:00 - 18:00 </p>
          <p style="font-size: 12px;">Samedi: 9:00 - 17:00</p>
          <p style="font-size: 12px;">Dimanche: Fermé </p>
                    </center>
                    
                </div>
                <div class="column">
                    <center>
                        <p><strong>Direction</strong></p>
                    <p style="font-size: 12px;">Lundi: 8:00 - 17:00</p>
          <p style="font-size: 12px;">Mardi: 8:00 - 21:00</p>
          <p style="font-size: 12px;">Mercredi: 8:00 - 17:00 </p>
          <p style="font-size: 12px;">Jeudi: 8:00 - 21:00</p>
          <p style="font-size: 12px;">Vendredi: 8:00 - 18:00 </p>
          <p style="font-size: 12px;">Samedi: 9:00 - 17:00</p>
          <p style="font-size: 12px;">Dimanche: Fermé </p>
                    </center>
                    
                </div> 
            </div>
      </div>
  </div>
  
  <div class="column_two">
      <p style="color: brown; font-size: 30px;">Formulaire de contact</p>
      <form>
         <input type="text" name="nom" placeholder="Nom" style="height: 40px;
            width: 100%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;">
          
          <input type="email" name="nom" placeholder="Email" style="height: 40px;
            width: 100%;
            padding: 12px;
            margin-top: 4px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 4px;
            resize: vertical;">
          
          <textarea id="subject" name="subject" placeholder="Votre message" style="height:200px;
  width: 100%;
  padding: 12px;
  margin-top: 4px;
            margin-bottom: 4px;
  border: 1px solid #ccc;
  border-radius: 4px;
  resize: vertical;"></textarea>
      
          <input type="submit" value="Envoyer Message" style="
  background-color: brown;
  color: white;
  padding: 12px 20px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  float: right;">
       </form>
      
  </div>
  
  
</div> 
            </div>
            
            
   
                <jsp:include page="footeruser.jsp"/>

    </body>
</html>
