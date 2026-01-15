
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.IOException;
import java.io.OutputStream;
import static java.lang.System.out;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/pdf"})
public class pdf extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/pdf");
        
        try (OutputStream out = response.getOutputStream()) {
            
            String parametre = request.getParameter("txtn");
            
            try {
                Connection con;
                Statement st;
                ResultSet rs;
                
                Class.forName("com.mysql.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestionLocationVoiture?zeroDateTimeBehavior=convertToNull","root","password");
                st = con.createStatement();
                
                String Query;
                Query = "select * from utilisateur";
                rs = st.executeQuery(Query);

                if(con != null) {
                    
                                try {
                Document documento = new Document();
                PdfWriter.getInstance(documento, out);
                documento.open();
                
                Paragraph par1 = new Paragraph();
                Font fontitulo = new Font(Font.FontFamily.HELVETICA,16,Font.BOLD,BaseColor.BLUE);
                par1.add(new Phrase("Salut tout le monde", fontitulo));
                par1.setAlignment(Element.ALIGN_CENTER);
                par1.add(new Phrase(Chunk.NEWLINE));
                par1.add(new Phrase(Chunk.NEWLINE));
                documento.add(par1);
                
                Paragraph par2 = new Paragraph();
                Font fondescrip = new Font(Font.FontFamily.TIMES_ROMAN,16,Font.NORMAL,BaseColor.BLACK);
                par2.add(new Phrase("Para hacer este reporte en formato PDF hacemos uso de la" + " " + "libreria iTextpdf.jar y el uso de servlet par programarlo, este documento es" + " " + "un claro ejempla", fondescrip));
                par2.setAlignment(Element.ALIGN_JUSTIFIED);
                par2.add(new Phrase(Chunk.NEWLINE));
                par2.add(new Phrase(Chunk.NEWLINE));
                documento.add(par2);
                
                
                // Amin'ilay image tsy maintsy extention .png vao mety 
                Image imagenes = Image.getInstance("/home/vatosoa/Documents/myproject netbeans/GestionLocationVOITURE/web/img/8.png");
                imagenes.setAlignment(Element.ALIGN_CENTER);
                // scaleToFit = la taille de l'image
                imagenes.scaleToFit(100,100);
                documento.add(imagenes);
                
                // PdfPTable(4) cela veut dire que 4 est le nombre de tableau
                PdfPTable tabla = new PdfPTable(4);
                PdfPCell celda1 = new PdfPCell(new Paragraph("Codigo",FontFactory.getFont("Arial", 12, Font.BOLD, BaseColor.BLUE)));
                PdfPCell celda2 = new PdfPCell(new Paragraph("Nombre",FontFactory.getFont("Arial", 12, Font.BOLD, BaseColor.BLUE)));
                PdfPCell celda3 = new PdfPCell(new Paragraph("Precio",FontFactory.getFont("Arial", 12, Font.BOLD, BaseColor.BLUE)));
                PdfPCell celda4 = new PdfPCell(new Paragraph("Precio",FontFactory.getFont("Arial", 12, Font.BOLD, BaseColor.BLUE)));
                
                tabla.addCell(celda1);
                tabla.addCell(celda2);
                tabla.addCell(celda3);
                tabla.addCell(celda4);
                
                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                
                }
                documento.add(tabla);
                
                documento.close();
            } catch (Exception ex) {
                ex.getMessage();
            }   
        }
    } catch(Exception ex) {
                ex.getMessage();
    }
} finally {
        out.close();
        }
}

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
