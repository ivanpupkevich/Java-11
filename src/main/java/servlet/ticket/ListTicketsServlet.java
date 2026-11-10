package servlet.ticket;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Database;
import model.Ticket;
import model.Wagon;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ListTicketsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String wagonIdParam = req.getParameter("wagon_id");
            if (wagonIdParam != null && !wagonIdParam.isEmpty()) {
                int wagonId = Integer.parseInt(wagonIdParam);
                List<Ticket> tickets = Database.getTicketsByWagon(wagonId);
                Wagon wagon = Database.getWagonById(wagonId);
                req.setAttribute("tickets", tickets);
                req.setAttribute("wagon", wagon);
            } else {
                List<Ticket> tickets = Database.getAllTickets();
                req.setAttribute("tickets", tickets);
            }
            req.getRequestDispatcher("/WEB-INF/jsp/tickets.jsp").forward(req, resp);
        } catch (SQLException | NumberFormatException e) {
            throw new ServletException(e);
        }
    }
}