package servlet.wagon;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Database;
import model.Wagon;

import java.io.IOException;
import java.sql.SQLException;

public class EditWagonServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Wagon wagon = Database.getWagonById(id);
            req.setAttribute("wagon", wagon);
            req.getRequestDispatcher("/WEB-INF/jsp/wagon-form.jsp").forward(req, resp);
        } catch (SQLException | NumberFormatException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        Wagon wagon = new Wagon();
        wagon.setId(Integer.parseInt(req.getParameter("id")));
        wagon.setNumber(Integer.parseInt(req.getParameter("number")));
        wagon.setType(req.getParameter("type"));
        wagon.setConductorName(req.getParameter("conductor_name"));
        wagon.setNonSmoking("on".equals(req.getParameter("is_non_smoking")));

        // Установка количества мест и базовой цены
        switch (wagon.getType()) {
            case "coupe":
                wagon.setSeats(40);
                wagon.setBasePrice(45.00);
                break;
            case "platskart":
                wagon.setSeats(60);
                wagon.setBasePrice(30.00);
                break;
            case "common":
                wagon.setSeats(90);
                wagon.setBasePrice(20.00);
                break;
        }

        // Сохраняем текущее количество свободных мест
        try {
            Wagon oldWagon = Database.getWagonById(wagon.getId());
            int soldSeats = oldWagon.getSeats() - oldWagon.getFreeSeats();
            wagon.setFreeSeats(wagon.getSeats() - soldSeats);

            Database.updateWagon(wagon);
            resp.sendRedirect(req.getContextPath() + "/wagons");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
