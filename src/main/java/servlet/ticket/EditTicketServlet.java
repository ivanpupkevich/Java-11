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

public class EditTicketServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Ticket ticket = Database.getTicketById(id);
            Wagon wagon = Database.getWagonById(ticket.getWagonId());
            req.setAttribute("ticket", ticket);
            req.setAttribute("wagon", wagon);
            req.getRequestDispatcher("/WEB-INF/jsp/ticket-form.jsp").forward(req, resp);
        } catch (SQLException | NumberFormatException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        Ticket ticket = new Ticket();
        ticket.setId(Integer.parseInt(req.getParameter("id")));
        ticket.setWagonId(Integer.parseInt(req.getParameter("wagon_id")));
        ticket.setSeatNumber(Integer.parseInt(req.getParameter("seat_number")));
        ticket.setChild("on".equals(req.getParameter("is_child")));
        ticket.setIncludesLuggage("on".equals(req.getParameter("includes_luggage")));
        ticket.setPassengerName(req.getParameter("passenger_name"));

        try {
            Wagon wagon = Database.getWagonById(ticket.getWagonId());
            double price = wagon.getPriceWithSmoking();
            if (ticket.isChild()) {
                price = price * 0.5;
            } else if (ticket.isIncludesLuggage()) {
                price = price * 1.2;
            }
            ticket.setFinalPrice(price);

            Database.updateTicket(ticket);
            resp.sendRedirect(req.getContextPath() + "/tickets?wagon_id=" + ticket.getWagonId());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}