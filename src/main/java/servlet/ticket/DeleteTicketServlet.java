package servlet.ticket;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Database;
import java.io.IOException;
import java.sql.SQLException;

public class DeleteTicketServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String[] ids = req.getParameterValues("id");
        String wagonId = req.getParameter("wagon_id");
        if (ids != null) {
            try {
                for (String id : ids) {
                    Database.deleteTicket(Integer.parseInt(id));
                }
            } catch (SQLException | NumberFormatException e) {
                throw new ServletException(e);
            }
        }
        resp.sendRedirect(req.getContextPath() + "/tickets?wagon_id=" + wagonId);
    }
}