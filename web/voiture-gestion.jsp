<%-- 
    Document   : gestion-voitures
    Created on : 15 août 2019, 22:48:47
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Gestion Voitures</title>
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
        ps=con.prepareStatement("select * from voiture");
        rs=ps.executeQuery();
        %>

        <%--PDF VOITURE--%>               
        <div class="container" style="width: 100%;margin-top: -20px;padding: 50px;">
            <h1>Liste des Voitures</h1>
            
            <div style="float: right; margin-top: -5%;" >
                <div class="">
                    <form name="GestionLocationVOITURE" action="/GestionLocationVOITURE/pdfvoiture">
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
                <button data-toggle="modal" data-backdrop="false" href="#formulaire" class="btn btn-info btn-lg " style="width: 170px;margin-top:0%;margin-bottom: 0%; ">Ajouter Voiture</button>
            </div> 
            
            <!--debut Modal ajout bootstrap-->
            <div class="col-md-6 col-xs-12 col-md-offset-3" >
                <div class="modal fade" id="formulaire" >
                    <div class="modal-dialog">
                        <div class="modal-content"style="background-color: #f9f9f9">
                            <div class="modal-header" style="background-color: #f9f9f9">
                                <h4 class="modal-title">Ajout De Voiture</h4>            
                                <button type="button" class="close" data-dismiss="modal" style="color: red;">x</button>
                            </div>
                            <div class="modal-body">
                                <form action="" name="f" id="modalForm" method="post" onsubmit=" return verifForm(this)">
                                <div class="form-group">

                                    <label for="" class="control-label">VOITURE :</label>
                                    <div class="input-group" >
                                        <input style="text-transform: uppercase;" value="Voiture" type="text" name="MATRICULE" autocomplete="off" class="form-control " required="" onblur="IsExisteDeja(this)">
                                    </div>

                                    <label for="" class="control-label"> MARQUE :</label>
                                    <div class="input-group">
                                        <input type="text" required="" name="MARQUE" value="" autocomplete="off" class="form-control" >
                                    </div>

                                    <label for="" class="control-label">MODELE :</label>
                                    <div class="input-group">
                                        <input type="text" required="" name="MODELE" value="" autocomplete="off" class="form-control" >
                                    </div>

                                    <label for="" class="control-label">KILOMETRAGE :</label>
                                    <div class="input-group">
                                        <input type="text" required="" name="KM" value="" autocomplete="off" class="form-control" >
                                    </div>

                                    <label for="" class="control-label">ANNEE :</label>
                                    <div class="input-group">
                                        <input type="date" required="" name="ANNEE" value="" autocomplete="off" class="form-control" >
                                    </div>

                                    <label for="" class="control-label">CARBURANT :</label>
                                    <div class="input-group">
                                        <input type="text" required="" name="CARBURANT" value="" autocomplete="off" class="form-control" >
                                    </div>

                                    <label for="" class="control-label">PRIX :</label>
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

           <%--CODE JAVA POUR L'AJOUT DE VOITURE DE LISTE DE DONNEES--%>
            <%
            // comment faire pour enregistrer une variable de type int
            //variable qui doit être int 
            try {
                PreparedStatement pstt;
                String matricule, km, prix;
                //variable string
                String marque, modele, annee, carburant;

                //comment faire pour le variable de type int 
                //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
                matricule = request.getParameter("MATRICULE");
                marque = request.getParameter("MARQUE");
                modele = request.getParameter("MODELE");
                km = request.getParameter("KM");
                annee =request.getParameter("ANNEE");
                carburant =request.getParameter("CARBURANT");
                prix =request.getParameter("PRIX");

                if( matricule!=null && marque!=null && modele!= null && km!=null && annee!=null && carburant!=null && prix!=null) {
                    pstt=con.prepareStatement("insert into voiture(matricule, marque, modele, km, annee, carburant, prix)values('"+matricule+"','"+marque+"','"+modele+"','"+km+"','"+annee+"','"+carburant+"','"+prix+"')");
                    pstt.executeUpdate();
                    response.sendRedirect("voiture-gestion.jsp");
                }
            } catch(Exception e) {
                out.println("<p style='position:relative;float:right;right:50px;margin-top:8%;color:red'>ERREUR DANS UN CHAMP OU CHAMP VIDE!</p>");                
            }
            %> 
            
            <%--RECHERCHE AVEC VOITURE OU MODELE--%>
            <form method="post" action="">    
                <div style="float: right; margin-top: -3%;left: 66%; width: 350px;" >
                    <div class="">
                        <div class="">
                            <input type="text" name="search" class="form-control" placeholder="Entrer voiture ou modèle" autocomplete="off">
                            <div class="">
                                <button type="submit" value="Rechercher" class="btn btn-info" style="margin-bottom: 6%;float: right; margin-top: -10%">Rechercher</button>
                            </div>
                        </div>
                    </div>
                </div>
                <br><br>
                <table class="table table-bordered" >
                    <tr>
                        <th class="text-center">Voiture</th>
                        <th class="text-center">Marque</th>
                        <th class="text-center">Modèle</th>
                        <th class="text-center">Km</th>
                        <th class="text-center">Année</th>
                        <th class="text-center">Carburant</th>
                        <th class="text-center">Prix</th>
                        <th class="text-center">Action</th>
                    </tr>
                    <%--CODE JAVA POUR LE RECHERCHE--%>
                    <%
                    //search        
                    String search = request.getParameter("search");
                    String Query;
                    Statement stm = con.createStatement();
                    if(search!=null) {
                        Query = "select id,matricule,marque,modele,km,date_format(annee,'%d/%m/%Y') as annee,carburant,prix from voiture where matricule like '%"+search+"%' or modele like '%"+search+"%'";
                    } else {
                        Query = "select id,matricule,marque,modele,km,date_format(annee,'%d/%m/%Y') as annee,carburant,prix from voiture order by id desc";
                    }
                    rs = stm.executeQuery(Query);
                    //fin search
                    while(rs.next()){
                    %>
                    <tr>
                        <td class="text-center"><%= rs.getString("matricule")%></td>
                        <td class="text-center"><%= rs.getString("marque")%></td>
                        <td class="text-center"><%= rs.getString("modele")%></td>
                        <td class="text-center"><%= rs.getString("km")%></td>
                        <td class="text-center"><%= rs.getString("annee")%></td>
                        <td class="text-center"><%= rs.getString("carburant")%></td>
                        <td class="text-center"><%= rs.getString("prix")%></td>
                       
                        <td class="text-center">
                            <a href="voitureModifier.jsp?id=<%= rs.getInt("id")%>" class="btn btn-primary btn-sm">Modifier</a>
                            <a href="voitureSupprimer.jsp?id=<%= rs.getInt("id")%>" class="btn btn-danger btn-sm">Supprimer</a>
                            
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
                     MARQUE : {
                       required : true;
                     },
                     MODELE : {
                         required :true;
                     }
                     KM : {
                         required :true;
                     }
                     ANNEE : {
                         required :true;
                     }
                     CARBURANT : {
                         required :true;
                     }
                     PRIX : {
                         required :true;
                     }
           },
         });
        </script>
    </body>
</html>

    