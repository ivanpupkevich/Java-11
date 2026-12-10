package filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String path = req.getRequestURI();
        String contextPath = req.getContextPath();

        // Публичные страницы (доступны всем)
        boolean isPublicPage = path.equals(contextPath + "/") ||
                path.equals(contextPath + "/index.html") ||
                path.equals(contextPath + "/login") ||
                path.startsWith(contextPath + "/css/") ||
                path.startsWith(contextPath + "/js/") ||
                path.startsWith(contextPath + "/assets/");

        if (isPublicPage) {
            chain.doFilter(request, response);
            return;
        }

        // Проверяем авторизацию
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(contextPath + "/login");
            return;
        }

        // Проверяем права доступа
        model.User user = (model.User) session.getAttribute("user");

        // Администратор имеет доступ ко всему
        if (user.isAdmin()) {
            chain.doFilter(request, response);
            return;
        }

        // Кассир не может управлять пользователями
        boolean isAdminPage = path.contains("/users") ||
                path.contains("/user-form") ||
                path.contains("/add-user") ||
                path.contains("/edit-user") ||
                path.contains("/delete-user");

        if (isAdminPage && !user.isAdmin()) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Доступ запрещен");
            return;
        }

        // Управление билетами доступно кассиру и администратору
        boolean isTicketManagement = path.contains("/add-ticket") ||
                path.contains("/edit-ticket") ||
                path.contains("/delete-ticket");

        if (isTicketManagement && !user.isCashier()) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Доступ запрещен");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}
