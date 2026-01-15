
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

@WebServlet(urlPatterns={"/pdflocation"})
public class pdflocation extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/pdflocation");
        try (OutputStream out = response.getOutputStream()) {
            try {
                Connection con;
                Statement st;
                ResultSet rs;
                Class.forName("com.mysql.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestionLocationVoiture?zeroDateTimeBehavior=convertToNull","root","password");
                st = con.createStatement();
                String Query;
                Query = "select * from location";
                rs = st.executeQuery(Query);                
                if(con!=null) {
                    try {
                        Document document = new Document();
                        PdfWriter.getInstance(document, out);
                        document.open();
                        Paragraph par1 = new Paragraph();
                        Font fontitulo = new Font(Font.FontFamily.HELVETICA,16,Font.BOLD,BaseColor.RED);
                        par1.add(new Phrase("Liste des locations", fontitulo));
                        par1.setAlignment(Element.ALIGN_CENTER);
                        par1.add(new Phrase(Chunk.NEWLINE));
                        par1.add(new Phrase(Chunk.NEWLINE));
                        document.add(par1);
                        
                        /*Paragraph par2 = new Paragraph();
                        Font fondescrip = new Font(Font.FontFamily.TIMES_ROMAN,12,Font.NORMAL,BaseColor.BLACK);
                        par2.add(new Phrase("Description du pdf",fondescrip));
                        par2.setAlignment(Element.ALIGN_JUSTIFIED);
                        par2.add(new Phrase(Chunk.NEWLINE));
                        par2.add(new Phrase(Chunk.NEWLINE));
                        document.add(par2);
                       */ 
                        
                        Image image = Image.getInstance("/home/vatosoa/Documents/myproject netbeans/GestionLocationVOITURE/web/img/logo.png");
                        image.setAlignment(Element.ALIGN_CENTER);
                        image.scaleToFit(100, 50);
                        document.add(image);
                        
                        PdfPTable table = new PdfPTable(8);
                        PdfPCell col1 = new PdfPCell(new Paragraph("ID",FontFactory.getFont("Arial",12,Font.BOLD,BaseColor.BLACK)));
                        PdfPCell col2 = new PdfPCell(new Paragraph("Voiture",FontFactory.getFont("Arial",12,Font.BOLD,BaseColor.BLACK)));
                        PdfPCell col3 = new PdfPCell(new Paragraph("Client",FontFactory.getFont("Arial",12,Font.BOLD,BaseColor.BLACK)));
                        PdfPCell col4 = new PdfPCell(new Paragraph("NBJ",FontFactory.getFont("Arial",12,Font.BOLD,BaseColor.BLACK)));
                        PdfPCell col5 = new PdfPCell(new Paragraph("Prix",FontFactory.getFont("Arial",12,Font.BOLD,BaseColor.BLACK)));
                        PdfPCell col6 = new PdfPCell(new Paragraph("Date",FontFactory.getFont("Arial",12,Font.BOLD,BaseColor.BLACK)));
                        PdfPCell col7 = new PdfPCell(new Paragraph("Lieu Depart",FontFactory.getFont("Arial",12,Font.BOLD,BaseColor.BLACK)));
                        PdfPCell col8 = new PdfPCell(new Paragraph("Lieu Arrivé",FontFactory.getFont("Arial",12,Font.BOLD,BaseColor.BLACK)));
                        
                        table.addCell(col1);
                        table.addCell(col2);
                        table.addCell(col3);
                        table.addCell(col4);
                        table.addCell(col5);
                        table.addCell(col6);
                        table.addCell(col7);
                        table.addCell(col8);
                    
                        while(rs.next()) {
                            table.addCell(rs.getString(1));
                            table.addCell(rs.getString(2));
                            table.addCell(rs.getString(3));
                            table.addCell(rs.getString(4));
                            table.addCell(rs.getString(5));
                            table.addCell(rs.getString(6));
                            table.addCell(rs.getString(7));
                            table.addCell(rs.getString(8));
                        }
                        document.add(table);
                        
                        document.close();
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
