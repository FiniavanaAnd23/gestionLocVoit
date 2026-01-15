<%-- 
    Document   : deconnection
    Created on : 30 août 2019, 23:15:01
    Author     : vatosoa
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Deconnexion</title>
    </head>
    <body>

        <%
            session.invalidate();
            response.sendRedirect("login.jsp");
        %>

    </body>
</html>
