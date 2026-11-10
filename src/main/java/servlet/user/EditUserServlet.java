package servlet.user;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Database;
import model.User;
import java.io.IOException;
import java.sql.SQLException;

public class EditUserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            User user = Database.getUserByLogin(Database.getAllUsers().stream()
                    .filter(u -> u.getId() == id).findFirst().get().getLogin());
            req.setAttribute("user", user);
            req.getRequestDispatcher("/WEB-INF/jsp/user-form.jsp").forward(req, resp);
        } catch (NumberFormatException | SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        User user = new User();
        user.setId(Integer.parseInt(req.getParameter("id")));
        user.setLogin(req.getParameter("login"));
        user.setFullName(req.getParameter("full_name"));
        user.setRole(req.getParameter("role"));

        try {
            Database.updateUser(user);
            resp.sendRedirect(req.getContextPath() + "/users");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}