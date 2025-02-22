package servlet;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.DBConnection;

@WebServlet("/BookingServlet")
public class BookingServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int slotId = Integer.parseInt(request.getParameter("slotId"));
        HttpSession session = request.getSession();
        int userId = (int) session.getAttribute("userId");

        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO bookings (user_id, slot_id) VALUES (?, ?)");
            ps.setInt(1, userId);
            ps.setInt(2, slotId);
            ps.executeUpdate();

            PreparedStatement updateSlot = conn.prepareStatement("UPDATE parking_slots SET status='booked' WHERE id=?");
            updateSlot.setInt(1, slotId);
            updateSlot.executeUpdate();

            response.sendRedirect("dashboard.jsp?msg=Booking successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
