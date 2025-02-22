<%@ page import="java.sql.*, dao.DBConnection" %>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
</head>
<body>
    <h2>Welcome, <%= session.getAttribute("userName") %></h2>

    <h3>Available Parking Slots</h3>
    <form action="BookingServlet" method="post">
        <select name="slotId">
            <%
                Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM parking_slots WHERE status='available'");
                while (rs.next()) {
            %>
                <option value="<%= rs.getInt("id") %>"><%= rs.getString("slot_number") %></option>
            <% } %>
        </select>
        <button type="submit">Book Slot</button>
    </form>
</body>
</html>

