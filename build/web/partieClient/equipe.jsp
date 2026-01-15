<%-- 
    Document   : equipe
    Created on : 11 août 2019, 08:22:30
    Author     : vatosoa
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Equipe</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        
        <link rel="stylesheet" href="css/bootstrap.css" type="text/css"/>
        <link rel="stylesheet" href="css/style.css" type="text/css" />
    </head>
    <body>
                <jsp:include page="headeruser.jsp"/>

        
            <img class="fakeimg" src="img/13.jpg" style="height:300px;">
            
            <div style="position: absolute; top: 40%; color: white; margin-left: 20px;">
                <h1>Notre Equipe:</h1>
                <p style="">Nous ne sommes pas une équipe, nous sommes une famille!</p>
            </div>
            
        <div class="card2">
            <h2 style="color: brown">Rencontrez nos managers</h2>
            <!--Colonne-->
            <div class="row">
                <div class="column_four">
                    <img src="img/hanta.jpg" alt="Avatar" style="width:265px;height:200px; "> 
                    <br/><br/>
                    <p style="font-size: 12px;"><strong>RAHANTANIRINA Nomenjanahary Marie Odette</strong></p>
                    <p style="font-size: 12px;">Manager</p>
                    <p style="font-size: 12px;">phone</p>
                    <p style="font-size: 12px;">Mail</p>
                </div>
                <div class="column_four">
                    <img src="img/njaka.jpg" alt="Avatar" style="width:265px;height:200px; "> 
                    <br/><br/>
                    <p style="font-size: 12px;"><strong>RANAHARINJAKA Joe Sylvain</strong></p>
                    <p style="font-size: 12px;">Manager</p>
                    <p style="font-size: 12px;">phone</p>
                    <p style="font-size: 12px;">Mail</p>
                </div>
                <div class="column_four">
                    <img src="img/iando.jpg" alt="Avatar" style="width:265px;height:200px; "> 
                    <br/><br/>
                    <p style="font-size: 12px;"><strong>RATOVOMALALA Iando Fenohery Landry</strong></p>
                    <p style="font-size: 12px;">Manager</p>
                    <p style="font-size: 12px;">phone</p>
                    <p style="font-size: 12px;">mail</p>
                </div>
                <div class="column_four">
                    <img src="img/vatosoa.JPG" alt="Avatar" style="width:265px;height:200px; "> 
                    <br/><br/>
                    <p style="font-size: 12px;"><strong>RAZAFINDRAZAKA Vatosoa</strong></p>
                    <p style="font-size: 12px;">Manager</p>
                    <p style="font-size: 12px;">phone</p>
                    <p style="font-size: 12px;">mail</p>
                </div>
                
            </div>     
        </div>
            
            <div class="card2">
                <img src="img/map.jpg" height="400px" width="100%" style="margin: 0; margin-left: 0;padding: 0;"/>
            </div>
            
 
                <jsp:include page="footeruser.jsp"/>

    </body>
</html>
