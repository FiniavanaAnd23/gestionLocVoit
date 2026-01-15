<%-- 
    Document   : headeradmin
    Created on : 3 sept. 2019, 05:29:32
    Author     : vatosoa
--%>
<style>
    li {
  float: left;
}

li a {
  display: block;
  color: white;
  text-align: center;
  padding: 20px 22px;
  text-decoration: none;
}

li a:hover {
  background-color: #111;
  color: skyblue;
}
</style>

<link href="css/style.css" rel="stylesheet" type="text/css"/>
<p style="position: sticky; float:left; background-color: #333; color: white;margin: 0;padding: 0;overflow: hidden;background-color: #333;position: sticky;top: 0; text-decoration: none;z-index: 500;">
    <a href="aaccueil.jsp" style="text-decoration: none">
        <img src="img/logo.png" alt="" style="width: 650px; height: 67px">
    </a>
</p>
<ul style="list-style: none; text-decoration: none;list-style-type: none;margin: 0;padding: 0;overflow: hidden;background-color: #333;position: sticky;top: 0;z-index: 0;">
    <li style="list-style: none;"><a href="histogramme.jsp" style="text-decoration: none">Histogramme</a></li>
    <li style="list-style: none;"><a href="location.jsp" style="text-decoration: none">Location</a></li>
    <li style="list-style: none"><a href="voiture-gestion.jsp" style="text-decoration: none">Gestion Voiture</a></li>
    <li class="location" style="list-style: none">
                <a <%--href="javascript:void(0)"--%>style="text-decoration: none" href="client-gestion.jsp" class="locationbtn">Gestion Client</a>
                <%--<div class="location-content">
                    <a href='#'>Véhicules léger</a>
                    <a href='#'>Véhicules lourd</a>
                    <a href='#'>Voitures de luxe</a>
                </div>--%>
    </li>
    <li style="list-style: none"><a class="" href="aaccueil.jsp" style="text-decoration: none">Accueil</a></li>
            
</ul>

