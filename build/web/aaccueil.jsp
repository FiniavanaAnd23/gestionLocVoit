<%-- 
    Document   : aaccueil
    Created on : 13 août 2019, 04:44:42
    Author     : vatosoa
--%>

<%@page import="java.text.*"%>
<%@page import="java.util.*"%>
<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Accueil Admin</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link href="css/bootstrap.min.css" rel="stylesheet" type="text/css" />
        <link href="css/style.css" rel="stylesheet" type="text/css"/>
        <!--iil faudrait que je télécharge le jquery par ici-->
        <!--<link rel="stylesheet" href="https://code.jquery.com/ui/1.11.2/themes/smoothness/jquery-ui.css"/>-->
        
    </head>
    <body>
        
        <%--Inclure les fichiers headeradmin.jsp--%>
        <jsp:include page="headeradmin.jsp"/>
        
        <%  
        //initialisation des variables
        PreparedStatement ps;
        ResultSet rs;
        %>
        <!--<br><br/>-->
        
        <div class="container" style="width: 100%;margin-top: -20px;padding: 50px;">
            <h1>Liste Des Locataires</h1>
            
            <%--PDF alocation--%>
            <div style="float: right; margin-top: -5%;" >
                <div class="">
                    <form name="GestionLocationVOITURE" action="/GestionLocationVOITURE/pdfalocation">
                        <div class="">
                        <div class="">
                            <button type="submit" value="PDF" name="btnver" class="btn btn-dark btn-lg">PDF</button>
                        </div>
                        </div>
                    </form>
                </div>
            </div>
            <hr>
            <br><br>
            
            <%--Listage des locations entre 2dates et un nom de voiture--%>            
            <form method="post" action="">
                <div class="form-group" style="margin-top:-5%;">
                    <label class="form-control-lg">Voiture</label>
                    <select name="matricule" class="form-control-lg" style="width: 25%;">
                        <option value="disabled selected" class="form-control-lg" >Choisissez la voiture</option>
                        <%
                        ps = con.prepareStatement("select * from voiture");
                        rs = ps.executeQuery();
                        while(rs.next()) {
                        %>
                        <option value="<%=rs.getString("matricule") %>" class="form-control-lg" ><%=rs.getString("matricule")%></option>
                        <% } %>
                    </select>
                </div>
                <div  >
                    <div class="">
                        <div class="form-group" style="float: right; width: 30%; margin-top: -8%;margin-bottom: 2%; right: -20%">
                            <label class="form-control-lg">Date de</label>                            
                            <input style=" margin-top: -5%;" type="date" name="form_date" class="form-control" id="datepicker" autocomplete="off" >
                            <label class="form-control-lg">A Date</label>
                            <input style=" margin-top: -5%;" type="date" name="to_date" class="form-control" id="datepicker1" autocomplete="off">
                            <div class="">
                                <button type="submit" value="Lister" class="btn btn-info" style=" margin-top: 5%; float: right;">Lister</button>
                            </div>
                        </div>
                    </div>
                </div>
            </form>
            
            <%--CODE JAVA POUR LISTAGE ENTRE 2DATES ET UN NOM DE VOITURE--%>
            <%
            String matricule = request.getParameter("matricule");
            String form_date = request.getParameter("form_date");
            String to_date = request.getParameter("to_date");

            //entre date qui ne marche pas encore
            Statement stat = con.createStatement();
            String Sql;
            if(matricule!=null && form_date!=null && to_date!=null) {
                Sql = "select id,iduser,matricule,date_format(date,'%d/%m/%Y') as date,prix,nbj from location where date between '"+form_date+"' and '"+to_date+"' and matricule='"+matricule+"'";
                        // ou Sql = "select * from location where date >='"+form_date+"' and date <= '"+to_date+"' and matricule="+matricule+"";
            } else {
                Sql = "select id,iduser,matricule,date_format(date,'%d/%m/%Y') as date,prix,nbj from location order by id desc"; 
            } 
            rs = stat.executeQuery(Sql);
            %>

            
            <table class="table table-bordered">
                <tr>
                    <th class="text-center">Locataire</th>
                    <th class="text-center">Voiture</th>
                    <th class="text-center">Date Location</th>
                    <th class="text-center">Loyer Journalier</th>
                    <th class="text-center">Nombre de jours</th>
                    <th class="text-center">Montant</th>
                </tr>
                <%--MAKA an'le donnée dans BD--%>
                <% 
                //rs = ps.executeQuery();
                while(rs.next()){
                %>
                <tr>
                    <td class="text-center"><%= rs.getString("iduser")%></td>
                    <td class="text-center"><%= rs.getString("matricule")%></td>
                    <td class="text-center"><%= rs.getString("date")%></td>
                    <td class="text-center"><label name="<%= rs.getInt("prix")%>"><%= rs.getInt("prix")%></label></td>
                    <td class="text-center" onblur="calculTotal(this)"><label name="<%= rs.getInt("nbj")%>"><%= rs.getInt("nbj")%></label></td>
                    <td class="text-center">
                        <label name="total">
                            <%--Calcul de montant=prix*nombre de jour--%>
                             <% 
                             int prix = rs.getInt("prix"); 
                             int nbj = rs.getInt("nbj");
                             int montant = prix * nbj;
                            %>
                            <%= montant %>
                        </label>
                    </td>
                </tr>
                <% }  %> 
                 <tr style="border:0">
                    <th class="noborder"></th>
                    <th class="noborder"></th>
                    <th class="noborder"></th>                    
                    <th class="noborder"></th>                    
                    <th class="text-center">TOTAL</th>
                    <th class="text-center">
                        <%--Calcul de montant total--%>
                        <%
                        int montantTotal=0;
                        rs = stat.executeQuery(Sql);
                        while(rs.next()){
                        int prix = rs.getInt("prix");  
                        int nbj = rs.getInt("nbj");  
                        montantTotal = montantTotal+(prix * nbj); 
                        }
                        %> 
                        <%= montantTotal %>
                    </th>
                </tr>
                <style>
                    th.noborder{
                        visibility: hidden;
                    }
                </style>
                
            </table>
        </div>
                    
        <%--LISTAGE DES EFFECTIF ET MONTANT TOTAL DES LOCATIONS--%>
        <div class="container" style="width: 100%;margin-top: -20px;padding: 50px;">            
            <h3>Effectif Et Montant Total Des Locations Par Voitures</h3>
            <hr>
            <form method="post" action="">
                <div style="position: relative; margin-top: 3%;left: 0%; width: 600px;" >
                    <div class="form-group">
                        <div class="input-group" >
                            <label class="form-control-lg">Date de</label>                            
                            <input style="border-radius: 4px; " type="date" name="date_form" class="form-control" id="datepicker" autocomplete="off" >
                            <label class="form-control-lg">A Date</label>
                            <input style="border-radius: 4px;" type="date" name="date_to" class="form-control" id="datepicker1" autocomplete="off">
                            <div class="input-group-btn">
                                <button type="submit" value="Lister" class="btn btn-info ">Lister</button>
                            </div>
                        </div>
                    </div>
                </div>
            </form>
            <%--CODE JAVA POUR LISTAGE ENTRE 2DATES--%>            
            <%
            ResultSet rst;
            String date_form = request.getParameter("date_form");
            String date_to = request.getParameter("date_to");

            //entre date qui ne marche pas encore
            Statement stm = con.createStatement();
            String Sql1;
            if(date_form!=null && date_to!=null) {
                Sql1 = "select * from voiture where annee between '"+date_form+"' and '"+date_to+"' ";
                        // ou Sql = "select * from location where date >='"+form_date+"' and date <= '"+to_date+"' and matricule="+matricule+"";
            } else {
                Sql1 = "select * from voiture"; 
            } 
            rst = stm.executeQuery(Sql1);
            %>
            <table class="table table-bordered">
                <tr>
                    <th class="text-center">Voiture</th>
                    <th class="text-center">Effectif</th>
                    <th class="text-center">Total</th>
                </tr>
                <%--
                while(rs.next()){
                --%>
                <tr>
                    <%--maka an'le donnée dans bd sady manao jointure ihany koa amin'le calcul effectif et montant--%>                    
                    <% 
                        String q = "select voiture.matricule as matricule, count(voiture.matricule) as effectif, sum(location.nbj * location.prix) as total from location,voiture where location.matricule=voiture.matricule group by voiture.matricule order by voiture.matricule";
                        PreparedStatement pst = con.prepareStatement(q);
                        ResultSet rt = pst.executeQuery();
                        while(rt.next()){
                    %>
                    <td class="text-center"><%= rt.getString("matricule")%></td>
                    <td class="text-center"><%= rt.getInt("effectif")%></td>
                    <td class="text-center"><%= rt.getInt("total")%></td>
                </tr>
                <% } %>
                <%-- } --%>                
            </table>
        </div>
       
        <%-- 
        <hr>
        <jsp:include page="footeradmin.jsp"/>
        --%>
        
        <%--CODE JAVASCRIPT POUR LA CONVERSION DES DATES--%>    
        <script src="js/jquery-3.4.1.min.js" type="text/javascript">
            $(function() {
                $("#datepicker").datepicker({changeMonth: true, changeYear: true});
                $("#datepicker").datepicker({"option", "dateFormat","yyyy-mm-dd"});
            });
        </script>
        <script src="js/jquery-3.4.1.min.js" type="text/javascript">
            $(function() {
                $("#datepicker1").datepicker({changeMonth: true, changeYear: true});
                $("#datepicker1").datepicker({"option", "dateFormat","yyyy-mm-dd"});
            });
        </script>
        <%--script src="js/jquery-3.4.1.min.js" type="text/javascript">
            function calculTotal(champ)
                {
                    document.form.elements["total"].value = champ.value * document.form.elements["prix"].Value;
                }
        </script--%>
    </body>
    
</html>
