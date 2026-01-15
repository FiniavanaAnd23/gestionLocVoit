<%-- 
    Document   : connectBD
    Created on : 3 sept. 2019, 06:09:50
    Author     : vatosoa
--%>

<%@page import="java.sql.*"%>

<%
//connection a la bd
Connection con;
String url="jdbc:mysql://localhost:3306/gestionLocationVoiture?zeroDateTimeBehavior=convertToNull";
String Driver="com.mysql.jdbc.Driver";
String user="root";
String clave="password";

Class.forName(Driver);
con = DriverManager.getConnection(url,user,clave);
%>
