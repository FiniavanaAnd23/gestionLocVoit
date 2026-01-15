<%@ page import="java.io.*" %>
<%@ page import="java.sql.*" %>
<%@ page import="java.util.*" %>

<%!
// --- String Join Function
public String join(ArrayList<?> arr, String del)
{

    StringBuilder output = new StringBuilder();

    for (int i = 0; i < arr.size(); i++)
    {

        if (i > 0) output.append(del);

        // --- Quote strings, only, for JS syntax
        if (arr.get(i) instanceof String) output.append("\"");
        output.append(arr.get(i));
        if (arr.get(i) instanceof String) output.append("\"");
    }

    return output.toString();
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>Histogramme</title>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE-edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link href="css/bootstrap.min.css" rel="stylesheet" type="text/css" />
    <link href="css/style.css" rel="stylesheet" type="text/css"/>
    <script type="text/javascript" src="https://cdn.zingchart.com/zingchart.min.js"></script>
    <script src="js/zingchart.min.js" type="text/javascript"></script>
</head>
<body>
    
    <%--Inclure les fichiers headeradmin.jsp--%>                   
    <jsp:include page="headeradmin.jsp"/>
    
    <div class='container' style="width: 100%;margin-top: -20px;padding: 50px;">
        <script>
            <%
                Class.forName("com.mysql.jdbc.Driver").newInstance();

                final String host = "jdbc:mysql://localhost:3306/gestionLocationVoiture?zeroDateTimeBehavior=convertToNull";
                final Connection con = DriverManager.getConnection(host, "root", "password");
                String query = "select utilisateur.nom,location.prix from utilisateur, location where utilisateur.id=location.iduser";
                final Statement st = con.createStatement();
                final ResultSet rs = st.executeQuery(query);

                ArrayList<String> nom = new ArrayList<String>();
                ArrayList<Integer> total = new ArrayList<Integer>();

                while(rs.next())
                {
                    nom.add(rs.getString("nom"));
                    total.add(Integer.parseInt(rs.getString("prix")));
                }

                con.close();
            %>

            var nomData = [<%= join(nom, ",") %>];
            var totalData = [<%= join(total, ",") %>];

        </script>
        <script>
        window.onload = function()
        {
            zingchart.render
            ({
                id:"myChart",
                width:"100%",
                height:400,
                data:
                {
                    "type":"bar",
                    "title":
                    {
                        "text":"Chiffre d'affaire par client"
                    },
                    "scale-x":
                    {
                        "labels": nomData
                    },
                    "plot":
                    {
                        "line-width":1
                    },
                    "series":
                    [
                        {
                          "values":totalData
                        }
                    ]
                }
            });
        };
        </script>
        <h1>Histogramme</h1>
        <hr>
        <br>
        <div id="myChart"></div>
    </div>
</body>
</html>