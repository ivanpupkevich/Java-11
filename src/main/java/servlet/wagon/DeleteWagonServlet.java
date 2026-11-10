package servlet.wagon;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Database;

import java.io.IOException;
import java.sql.SQLException;

public class DeleteWagonServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String[] ids = req.getParameterValues("id");
        if (ids != null) {
            try {
                for (String id : ids) {
                    Database.deleteWagon(Integer.parseInt(id));
                }
            } catch (SQLException | NumberFormatException e) {
                throw new ServletException(e);
            }
        }
        resp.sendRedirect(req.getContextPath() + "/wagons");
    }
}