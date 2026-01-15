<%-- 
    Document   : locationok
    Created on : 11 août 2019, 08:14:01
    Author     : vatosoa
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Locationok</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        
        <!--<link href="css/bootstrap.min.css" rel="stylesheet">-->
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
        
        
    </head>
    <body>
        <%--
        <div class="header">
  
            <p class="ppetit">Login</p>
         
            
</div>
        --%>
                <jsp:include page="headeruser.jsp"/>

        
            <img class="fakeimg" src="img/4.jpg" style="height:300px;">
            
            <div class="card1">
                <div class="row">
                    <div class="column middle">
                        <h2>Location éffectué avec succés! Poursuivez votre visite à notre agence <em style="color:brown; font-size: 40px;">Fiaratech</em></h2>
                    </div>
                    <div class="column side">
                        <p>
                            <%
                                out.println("Bienvenue nom utilisateur=login automatique");
                            %>
                        </p>
                        <a href="login.jsp"><button>Deconnection</button></a>
                    </div>
                </div>
            </div>
            
            <div class="card2"> 
                <!--Colonne-->
            <div class="row">
                <div class="column_three">
                    <div class="flip-card">
                        <div class="flip-card-inner">
                            <div class="flip-card-front">
                                <img src="img/7.jpeg" alt="Avatar" style="width:350px;height:200px; ">
                            </div>
                            <div class="flip-card-back">
                                <h1>Véhicules légers</h1> 
                                <p><img src="img/affic.png" style="width:50px;height:50px;">
                                <img src="img/notif.png" style="width:50px;height:50px;"></p>
                            </div>
                        </div>
                    </div>
                    <h3 style="color: brown">Véhicules légers</h3>
                    <p>Consulter notre gamme de voitures légers pour vos trajets longs et courts avec un confort absolu.</p>
                </div>
  
                <div class="column_three">
                    <div class="flip-card">
                        <div class="flip-card-inner">
                            <div class="flip-card-front">
                                <img src="img/11.jpg" alt="Avatar" style="width:350px;height:200px; ">
                            </div>
                            <div class="flip-card-back">
                                <h1>Véhicules lourds</h1> 
                                <p>icône</p> 
                                <p>icône pour afficher la photo comme une notification</p>
                            </div>
                        </div>
                    </div>
                    <h3 style="color: brown">Véhicules lourds</h3>
                    <p>Consulter notre gamme de véhicules lourds pour vos voyages en groupe ou pour le transport de marchandise.</p>
                </div>
  
                <div class="column_three">
                    <div class="flip-card">
                        <div class="flip-card-inner">
                            <div class="flip-card-front">
                                <img src="img/6.png" alt="Avatar" style="width:350px;height:200px; ">
                            </div>
                            <div class="flip-card-back">
                                <h1>Voitures de luxe</h1> 
                                <p>icône</p> 
                                <p>icône pour afficher la photo comme une notification</p>
                            </div>
                        </div>
                    </div>
                    <h3 style="color: brown">Voitures de luxe</h3>
                    <p>Consulter notre gamme de voitures de luxe qui embaillisse votre orgueil et votre fiérté.</p>
                </div>

            </div>     
        </div>
       
            <div class="card1">
            <div class="row">
                <div class="column_four">
                    <img src="img/icone1e.png" alt="Avatar" style="width:150px;height:150px; ">
                    <h2>Confort Absolu</h2>
                    <p>Conduiser avec les toutes caractéristiques de confort</p>
                </div>
  
                <div class="column_four">
                    <img src="img/icone2e.png" alt="Avatar" style="width:150px;height:150px; ">
                    <h2>Meilleure Technologie</h2>
                    <p>Nos voitures disposent de toutes dernières options technologiques</p>
                </div>
  
                <div class="column_four">
                    <img src="img/icone3.png" alt="Avatar" style="width:150px;height:150px; ">
                        <h2>Sécurité</h2>
                        <p>Nos voitures disponsent de toutes les mesures de sécurité</p>
                </div>
                    
                <div class="column_four">
                    <img src="img/icone4.png" alt="Avatar" style="width:150px;height:150px; ">
                    <h2>Top Performance</h2>
                    <p>Exploiter nos voitures avec les meilleures performances</p>
                </div>
            </div>        
        </div>  
            
        <div class="card2">
            <div class="row">
                <div class="column_two">
      <p style="color: brown; font-size: 30px;"><em style="font-size:35px; ">Bienvenue</em> au site web de FiaraTEch</p> 
    <p>Fiaratech vous permet de découvrir un univers exceptionnel du monde des locations des véhicules avec des prix CHOC</p>
  </div>
  
  <div class="column_two">
      
      <p style="color: brown; font-size: 30px;"><em style="font-size:35px; ">Chercher</em> DANS NOTRE INVENTAIRE</p> 
   
      <div class="card" style="height:325px; background-color: whitesmoke; width: 50%;float: left;">
           
          
<input type="text" id="fname" name="firstname" placeholder="Année Min" style="height: 40px;
            width: 40%;
            padding: 12px;
            margin-top: 15px;
            margin-left: 15px;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;"> 
<input type="text" id="fname" name="firstname" placeholder="Année Max" style="height: 40px;
            width: 40%;
            padding: 12px;
            margin-top: 4px;
            margin-left: 53%;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;
            position: relative;
            top: -17%;">
<input type="text" id="Style" name="firstname" placeholder="Style" style="height: 40px;
            width: 90%;
            padding: 12px;
            margin-top: 15px;
            margin-left: 15px;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;
            position: relative;
            top: -17%;">
<input type="text" id="Modèle" name="firstname" placeholder="Modèle" style="height: 40px;
            width: 90%;
            padding: 12px;
            margin-top: 15px;
            margin-left: 15px;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;
            position: relative;
            top: -17%;">
<input type="text" id="Make" name="firstname" placeholder="Make" style="height: 40px;
            width: 90%;
            padding: 12px;
            margin-top: 15px;
            margin-left: 15px;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;
            position: relative;
            top: -17%;">
      </div>
      
      <div class="card" style="position: relative; height:325px; background-color: whitesmoke; width: 50%; float: right; ">
<input type="text" id="fname" name="firstname" placeholder="Prix Min" style="height: 40px;
            width: 40%;
            padding: 12px;
            margin-top: 15px;
            margin-left: 15px;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;">
<input type="text" id="fname" name="firstname" placeholder="Prix Max" style="height: 40px;
            width: 40%;
            padding: 12px;
            margin-top: 4px;
            margin-left: 53%;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;
            position: relative;
            top: -17%;">
<input type="text" id="Km" name="firstname" placeholder="Kilomètrage Min" style="height: 40px;
            width: 40%;
            padding: 12px;
            margin-top: 15px;
            margin-left: 15px;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;
            position: relative;
            top: -18%;"> 
<input type="text" id="Km" name="firstname" placeholder="Kilomètrage" style="height: 40px;
            width: 40%;
            padding: 12px;
            margin-top: 4px;
            margin-left: 53%;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;
            position: relative;
            top: -35%;">
<input type="text" id="Modèle" name="firstname" placeholder="Boîte de vitesse" style="height: 40px;
            width: 90%;
            padding: 12px;
            margin-top: 15px;
            margin-left: 15px;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;
            position: relative;
            top: -34%;">
<input type="text" id="Make" name="firstname" placeholder="Mots clés" style="height: 40px;
            width: 90%;
            padding: 12px;
            margin-top: 15px;
            margin-left: 15px;
            margin-bottom: 10px;
            border: 1px solid #ccc;
            border-radius: 2px;
            resize: vertical;
            position: relative;
            top: -34%;">
      </div>
      <button class="btn_1">Rechercher</button>
  
  </div>
  
  
</div> 
            </div>
              
              <div class="card2">
            <div class="row">
            
              <div class="column side" style="width: 20%;">
                 <h3 style="color: brown;">VEHICULES RECENTS</h3>
                 <p>Choisir parmi la vaste</p>
                 <p>Selection récemment ajoutée à notre inventaire</p>
              </div>
               
              <div class="column middle" style="width: 80%; float: right;">
                  <div class="gallery_1">
  <a target="_blank" href="1.jpg">
    <img src="img/5.jpg" alt="Mountains" width="100px" height="50px">
  </a>
                      <div class="desc_1" style="font-size:10px;">
                          <p style="font: bold;">2012 Porsche Cayenne GTS</p>
                          <p>1 Owner, 26.273 miles</p>
                          <p style="font:bold;">$ 102.995</p>
                      </div>
</div>
                  
                          
                  
                  
              </div>
                
                
            </div>
                  
                  
                  
            </div>
              
              
              </div>
              
              <div class="card1">
                <img src="img/map.jpg" height="400px" width="100%" style="margin: 0; margin-left: 0;padding: 0;"/>

                  </div> 
              
              <div class="card2">
                  <div class="row">
  <div class="column_five">
       <h2>Financement.</h2>
       <img src="img/icone5.png" alt="Avatar" style="width:150px;height:150px; ">
  </div>
  
  <div class="column_five">
        <h2>Garantie.</h2>
        <img src="img/icone6.png" alt="Avatar" style="width:150px;height:150px; ">
  </div>
  
  <div class="column_five">
      <h2>Nos horaires de travail</h2>
      <p style="font-size: 12px;">Lundi: 8:00 - 17:00</p>
          <p style="font-size: 12px;">Mardi: 8:00 - 21:00</p>
          <p style="font-size: 12px;">Mercredi: 8:00 - 17:00 </p>
          <p style="font-size: 12px;">Jeudi: 8:00 - 21:00</p>
          <p style="font-size: 12px;">Vendredi: 8:00 - 18:00 </p>
          <p style="font-size: 12px;">Samedi: 9:00 - 17:00</p>
          <p style="font-size: 12px;">Dimanche: Fermé </p>


  </div>
                    
   <div class="column_five">
       <h2>A propos de nous.</h2>
    <img src="img/icone7.png" alt="Avatar" style="width:150px;height:150px; ">
  </div>
                      
  <div class="column_five">
       <h2>Comment nous trouver?</h2>
    <img src="img/icone8.png" alt="Avatar" style="width:150px;height:150px; ">
  </div>
</div>
                  
                  
         
              </div>
        
              <div class="haut-footer" style="background-color: #16181b; color: brown;
            padding: 50px;
            margin-top: -4px;
            width: 100%;">
              <div style="background-color: #16181b">
                  <div class="row">
                    <div class="column_four">
                       <p>icône</p>
                       <p> Chiffre automatique de vehicule libre</p>
                       <center><h3 style="color: white;">Véhicule en possession</h3></center>
                        
                    </div>
                    <div class="column_four">
                       <p>icône</p>
                       <p> Chiffre automatique de vehicule libre</p>
                       <center><h3 style="color: white;">Chiffre d'affaire</h3></center>
                    </div>
                    <div class="column_four">
                       <p>icône</p>
                       <p> Chiffre automatique de vehicule libre</p>
                       <center><h3 style="color: white;">Satisfaction des clients</h3></center>
                    </div>
                      <div class="column_four">
                       <p>icône</p>
                       <p> Chiffre automatique de vehicule libre</p>
                       <center><h3 style="color: white;">Assurances</h3></center>  
                      </div>
                  </div>
                  
                  </div>
              </div>
              
                <jsp:include page="footeruser.jsp"/>

    </body>
</html>