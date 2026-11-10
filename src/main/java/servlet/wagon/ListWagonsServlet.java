package servlet.wagon;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Database;
import model.Wagon;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ListWagonsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            List<Wagon> wagons = Database.getAllWagons();
            req.setAttribute("wagons", wagons);
            req.getRequestDispatcher("/WEB-INF/jsp/wagons.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}