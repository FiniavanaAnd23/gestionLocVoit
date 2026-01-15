<%-- 
    Document   : gestion-clients
    Created on : 13 août 2019, 04:51:56
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@include file="connectBD.jsp" %>

<!DOCTYPE html>
<html>
    <head>
        <title>Gestion Clients</title>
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
        ps=con.prepareStatement("select * from utilisateur");
        rs=ps.executeQuery();
        %>
        
        <!--<br><br/>-->
        <div class="container" style="width: 100%;margin-top: -20px;padding: 50px;">
            <h1>Liste des Clients</h1>
            
            <%--PDF Client--%>            
            <div style="float: right;margin-top:-5%;left: 30%; " >
                <div class="">
                    <form name="GestionLocationVOITURE" action="/GestionLocationVOITURE/pdfclient">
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
                <button data-toggle="modal" data-backdrop="false" href="#formulaire" class="btn btn-info btn-lg " style="width: 170px;margin-top:0%;margin-bottom: 0%; ">Ajouter Client</button>
            </div>
                         
            <!--debut Modal ajout bootstrap-->
            <div class="col-md-6 col-xs-12 col-md-offset-3" >
                <div class="modal fade" id="formulaire" >
                    <div class="modal-dialog">
                        <div class="modal-content"style="background-color: #f9f9f9">
                            <div class="modal-header" style="background-color: #f9f9f9">
                                <h4 class="modal-title">Ajout Du Client</h4>            
                                <button type="button" class="close" data-dismiss="modal" style="color: red;">x</button>
                            </div>
                            <div class="modal-body">
                                <form action="" name="f" id="modalForm" method="post" onsubmit=" return verifForm(this)">
                                <div class="form-group">
                                    <label for="" class="control-label">NOM :</label>
                                    <div class="input-group" >
                                        <input style="text-transform: uppercase;" value="" type="text" name="NOM" autocomplete="off" class="form-control " required="" onblur="IsExisteDeja(this)">
                                    </div>
                                    
                                    <label for="" class="control-label"> PRENOM :</label>
                                    <div class="input-group">
                                        <input type="text" required="" name="PRENOM" value="" autocomplete="off" class="form-control" >
                                    </div>
                                    
                                    <label for="" class="control-label">EMAIL :</label>
                                    <div class="input-group">
                                        <input type="email" required="" name="MAIL" value="" autocomplete="off" class="form-control" >
                                    </div>

                                    <label for="" class="control-label">NOM D'UTILISATEUR :</label>
                                    <div class="input-group">
                                        <input type="text" required="" name="LOGIN" value="" autocomplete="off" class="form-control" >
                                    </div>

                                    <label for="" class="control-label">MOT DE PASSE :</label>
                                    <div class="input-group">
                                        <input type="password" required="" name="PASSWORD" value="" autocomplete="off" class="form-control" >
                                    </div>

                                    <label for="" class="control-label">ADRESSE :</label>
                                    <div class="input-group">
                                        <input type="text" required="" name="ADRESSE" value="" autocomplete="off" class="form-control" >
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
            
           <%--CODE JAVA POUR L'AJOUT DU CLIENT--%>
            <%
            // Pour l'ajout du client
            PreparedStatement pst;    
            try{
            // comment faire pour enregistrer une variable de type int        
                String nom, prenom, mail, login, password, adresse;
                //comment faire pour le variable de type int 
                //cin = Integer.parseUnsignedInt(request.getParameter("txtCin"));
                nom = request.getParameter("NOM");
                prenom=request.getParameter("PRENOM");
                mail=request.getParameter("MAIL");
                login=request.getParameter("LOGIN");
                password=request.getParameter("PASSWORD");
                adresse=request.getParameter("ADRESSE");
                if(nom!=null && prenom!=null && mail!=null && login!=null && password!=null && adresse!=null) {
                    pst=con.prepareStatement("insert into utilisateur(nom, prenom, mail, login, password, adresse)values('"+nom+"','"+prenom+"','"+mail+"','"+login+"','"+password+"','"+adresse+"')");
                    pst.executeUpdate();
                    response.sendRedirect("client-gestion.jsp");
                }
            } catch(Exception e) {
                out.println("<p style='position:relative;float:right;right:-70px;margin-top:8%;color:red'>ERREUR DANS UN CHAMP. CHAMP VIDE!</p>");        
            }
            %>
            
            <%--RECHERCHE AVEC ID ET NOM D'UTILISATEUR DU CLIENT--%>            
            <form method="post" action="">
                <div style="float: right; margin-top: -3%;left: 66%; width: 350px;" >
                    <div class="">
                        <div class="">
                            <input type="text" name="search" class="form-control" placeholder="Entrer id ou nom d'utilisateur " autocomplete="off">
                            <div class="">
                                <button type="submit" value="Rechercher" class="btn btn-info" style="margin-bottom: 6%;float: right; margin-top: -10%">Rechercher</button>
                            </div>
                        </div>
                    </div>
                </div>
                <br>
                <%--LISTAGE DES TABLEAUX--%>                
                <table class="table table-bordered" >
                    <tr>
                        <th class="text-center">ID</th>
                        <th class="text-center">Nom</th>
                        <th class="text-center">Prenom</th>
                        <th class="text-center">Email</th>
                        <th class="text-center">Login</th>
                        <th class="text-center">Mot de passe</th>
                        <th class="text-center">Adresse</th>
                        <th class="text-center">Action</th>
                    </tr>
                    <%--CODE JAVA POUR LA RECHERCHE AVEC ID ET NOM D'UTILISATEUR--%>                    
                    <%
                    //search
                    Statement stat = con.createStatement();
                    String search = request.getParameter("search");
                    String Query;
                    try {
                        if(search!=null) {
                            Query = "select * from utilisateur where id like '%"+search+"%' or login like '%"+search+"%'";
                        } else {
                            Query = " select * from utilisateur order by id desc";
                        }

                        rs = stat.executeQuery(Query);
                    } catch (Exception e) {
                        out.println("<p style='position:relative;float:right;right:50px;margin-top:8%;color:red'>RECHERCHE VIDE.</p>");                    
                    }
                    //fin search
                    while(rs.next()){
                    %>            
                    <tr>
                        <td class="text-center"><%= rs.getString("id")%></td>
                        <td class="text-center"><%= rs.getString("nom")%></td>
                        <td class="text-center"><%= rs.getString("prenom")%></td>
                        <td class="text-center"><%= rs.getString("mail")%></td>
                        <td class="text-center"><%= rs.getString("login")%></td>
                        <td class="text-center"><%= rs.getString("password")%></td>
                        <td class="text-center"><%= rs.getString("adresse")%></td>
                        <td class="text-center">
                            <a href="clientModifier.jsp?id=<%= rs.getInt("id")%>" class="btn btn-primary btn-sm">Modifier</a>
                            <a href="clientSupprimer.jsp?id=<%= rs.getInt("id")%>" class="btn btn-danger btn-sm">Supprimer</a>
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
                    NOM : {
                      required : true;
                    },
                    PRENOM : {
                      required : true;
                    },
                    MAIL : {
                        required :true;
                    }
                    LOGIN : {
                        required :true;
                    }
                    PASSWORD : {
                        required :true;
                    }
                    ADRESSE : {
                        required :true;
                    }
          },
        });
     </script>
    </body>
</html>
    
    
