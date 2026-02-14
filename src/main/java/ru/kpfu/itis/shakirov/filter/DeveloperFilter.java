package ru.kpfu.itis.shakirov.filter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter(urlPatterns = {"/reservations/{userId}/books", "/reservations/{bookId}/users"}, filterName = "dev")
public class DeveloperFilter extends HttpFilter {

    @Override
    public void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
        Integer role = (Integer) request.getSession().getAttribute("role");

        if(role.equals(2) || role.equals(3)) {
            chain.doFilter(request, response);
        }
        else response.sendError(403, "Доступ только для разработчиков");
    }
}