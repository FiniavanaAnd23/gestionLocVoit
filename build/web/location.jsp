<%-- 
    Document   : location
    Created on : 15 août 2019, 22:52:10
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Location</title>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE-edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="css/style.css" type="text/css" />
        <link href="css/bootstrap.css" rel="stylesheet" type="text/css"/>
        <link href="css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
        <script src="js/jquery.js" type="text/javascript"></script>
        <script src="js/jquery-3.4.1.min.js" type="text/javascript"></script>
        <script src="js/bootstrap.min.js" type="text/javascript"></script>
        <script src="js/bootstrap.js" type="text/javascript"></script>
        
    </head>
    <body>
        
        <%--Inclure les fichiers headeradmin.jsp--%>       
        <jsp:include page="headeradmin.jsp"/>
       
        <%
        //initialisation des variables
        PreparedStatement ps;
        ResultSet rs;
        ps=con.prepareStatement("select * from location");
        rs=ps.executeQuery();
        %>
        
        <div class="container" style="width: 100%;margin-top: -20px;padding: 50px;">
            <h1>Liste des locations</h1>
            
            <%--PDF LOCATION--%>       
            <div style="float: right; margin-top: -5%;" >
                <div class="">
                    <form name="GestionLocationVOITURE" action="/GestionLocationVOITURE/pdflocation">
                        <div class="">
                            <div class="">
                                <button type="submit" value="PDF" name="btnver" class="btn btn-dark btn-lg">PDF</button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
            <hr>

            <%--bouton modal pour l'ajout--%>
            <div id="html">
                <button data-toggle="modal" data-backdrop="false" href="#formulaire" class="btn btn-info btn-lg " style="width: 170px;margin-top:0%;margin-bottom: 0%; ">Ajouter Location</button>
            </div>
            
            <!--debut Modal ajout bootstrap-->
            <div class="col-md-6 col-xs-12 col-md-offset-3" >
                <div class="modal fade" id="formulaire" >
                    <div class="modal-dialog">
                        <div class="modal-content"style="background-color: #f9f9f9">
                            <div class="modal-header" style="background-color: #f9f9f9">
                                <h4 class="modal-title">Ajout De Location</h4>            
                                <button type="button" class="close" data-dismiss="modal" style="color: red;">x</button>
                            </div>
                            <div class="modal-body">
                                <form action="" name="f" id="modalForm" method="post" onsubmit=" return verifForm(this)">
                            <div class="form-group">

                            <label for="" class="control-label">VOITURE :</label>
                            <div class="input-group" >
                                <input style="text-transform: uppercase;" value="Voiture" type="text" name="MATRICULE" autocomplete="off" class="form-control " required="" onblur="IsExisteDeja(this)">
                            </div>

                            <label for="" class="control-label"> NUM CLIENT :</label>
                            <div class="input-group">
                                <input type="text" required="" name="IDUSER" value="" autocomplete="off" class="form-control" >
                            </div>

                            <label for="" class="control-label">NOMBRE DE JOURS :</label>
                            <div class="input-group">
                                <input type="text" required="" name="NBJ" value="" autocomplete="off" class="form-control" >
                            </div>

                            <label for="" class="control-label">PRIX :</label>
                            <div class="input-group">
                                <input type="text" required="" name="PRIX" value="" autocomplete="off" class="form-control" >
                            </div>

                            <label for="" class="control-label">DATE :</label>
                            <div class="input-group">
                                <input type="date" required="" name="DATE" value="" autocomplete="off" class="form-control" >
                            </div>

                            <label for="" class="control-label">LIEU DE DEPART :</label>
                            <div class="input-group">
                                <input type="text" required="" name="LIEUDEPART" value="" autocomplete="off" class="form-control" >
                            </div>

                            <label for="" class="control-label">LIEU D'ARRIVE :</label>
                            <div class="input-group">
                                <input type="text" required="" name="PRIX" value="" autocomplete="off" class="form-control" >
                            </div>

                            <div class="form-group">
                                <button type="submit" class="btn btn-success" onclick="verifCode(this)" style="margin-top: 10px;">AJOUTER</button>
                                <button class="btn btn-danger" data-dismiss="modal" style="float: right; margin-top: 12px;">ANNULER</button>
                            </div>
                            </div>
                                </form>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
           <!--fin modal-->

            <%--CODE JAVA POUR LA LISTAGE DES DONNEES--%>       
            <%        
            PreparedStatement pse;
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
                    pse=con.prepareStatement("insert into location(matricule, iduser, nbj, prix, date, lieuDepart, lieuArrive)values('"+matricule+"','"+iduser+"','"+nbj+"','"+prix+"','"+date+"','"+lieuDepart+"','"+lieuArrive+"')");
                    pse.executeUpdate();
                    response.sendRedirect("location.jsp");
                }
            } catch(Exception e) {
                out.println("<p style='position:relative;float:right;right:-70px;margin-top:8%;color:red'>ERREUR DANS UN CHAMP OU CHAMP VIDE!</p>"); 
            }
            %>
            
            <%--RECHERCHE ENTRE UNE VOITURE OU UN NOM CLIENT--%>                   
            <form action="" method="post">                
                <div style="float: right; margin-top: -4%;left: 66%; width: 350px;" >
                    <div class="">
                        <div class="">
                            <input type="text" name="search" class="form-control" placeholder="Entrer voiture ou client " autocomplete="off">
                            <div class="">
                                <button type="submit" value="Rechercher" class="btn btn-info" style="margin-bottom: 6%;float: right; margin-top: -10%">Rechercher</button>
                            </div>
                        </div>
                    </div>
                </div>
            </form>
            <br>
            
            <form action="" method="post">            
                <table class="table table-bordered" >
                    <tr>
                        <th class="text-center">ID</th>
                        <th class="text-center">Voiture</th>
                        <th class="text-center">Client</th>
                        <th class="text-center">NBJ</th>
                        <th class="text-center">Prix</th>
                        <th class="text-center">Date</th>
                        <th class="text-center">Lieu Depart</th>
                        <th class="text-center">Lieu Arrivé</th>
                        <th class="text-center">Action</th>
                    </tr>
                    <%--CODE JAVA POUR RECHERCHE ET AFFICHAGE DES DONNES--%>       
                    <%
                    //search
                    Statement stat = con.createStatement();
                    String search = request.getParameter("search");
                    String Query;
                    if(search!=null) {
                        Query = "select id,matricule,iduser,nbj,prix,date_format(date,'%d/%m/%Y') as date,lieuDepart,lieuArrive from location where matricule like '%"+search+"%' or iduser like '%"+search+"%'";
                    } else {
                        Query = " select id,matricule,iduser,nbj,prix,date_format(date,'%d/%m/%Y') as date,lieuDepart,lieuArrive from location order by id desc";
                    }
                    rs = stat.executeQuery(Query);
                    //fin search
                    while(rs.next()){
                    %>
                    <tr>
                        <td class="text-center"><%= rs.getInt("id")%></td>
                        <td class="text-center"><%= rs.getString("matricule")%></td>
                        <td class="text-center"><%= rs.getString("iduser")%></td>
                        <td class="text-center"><%= rs.getString("nbj")%></td>
                        <td class="text-center"><%= rs.getString("prix")%></td>
                        <td class="text-center"><%= rs.getString("date")%></td>
                        <td class="text-center"><%= rs.getString("lieuDepart")%></td>
                        <td class="text-center"><%= rs.getString("lieuArrive")%></td>
                        <td class="text-center">
                            <a href="locationModifier.jsp?id=<%= rs.getInt("id")%>" class="btn btn-primary btn-sm">Modifier</a>
                            <a href="locationSupprimer.jsp?id=<%= rs.getInt("id")%>" class="btn btn-danger btn-sm">Supprimer</a>
                        </td>
                    </tr>
                    <% } %>
                </table>
            </form>
        </div>      
            
        <%--            
        <hr>    
        <jsp:include page="footeradmin.jsp"/>
        --%>
    
        <%--SCRIPT MODAL--%>
        <script type="text/javascript">
            $("modalForm").submit(function(e) {
            e.preventDefault();
            var $modalForm = $(this);
            $.post($modalForm.attr("action"), $modalForm.serialize())
                .done(function(data) {
                    $("#html").html(data);
                    $("#formulaire").modal("hide");
                    $("table").load('' ,function () {
                  });
                })
              });
            });
        </script>
        <script type="text/javascript">
            $("#modalForm").validate({
                       rules: {
                         MATRICULE : {
                           required : true;
                         },
                         IDUSER : {
                           required : true;
                         },
                         NBJ : {
                             required :true;
                         }
                         PRIX : {
                             required :true;
                         }
                         DATE : {
                             required :true;
                         }
                         LIEUDEPART :true;
                         }
                         LIEUARRIVE:true;
                         }
               },
             });
      </script>
    
    </body>
</html>

    