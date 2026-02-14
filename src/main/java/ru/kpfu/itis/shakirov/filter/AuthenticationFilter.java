package ru.kpfu.itis.shakirov.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = "/*", filterName = "Authentication")
public class AuthenticationFilter extends HttpFilter {

    @Override
    public void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        String uri = httpServletRequest.getRequestURI();
        HttpSession session = httpServletRequest.getSession(false);
        if(session != null && session.getAttribute("user") != null) {
            request.setAttribute("isAuthenticated", true);
            request.setAttribute("avatarPhotoPath", session.getAttribute("avatarPhotoPath"));
        }
        else request.setAttribute("isAuthenticated", false);
        if (session == null && !uri.contains("login") && !uri.contains("sign_up") && !uri.contains("handle")  && !uri.contains("ajax") && !uri.contains("main_page")) {
           ((HttpServletResponse) response).sendRedirect(request.getContextPath() + "/" + "login");
        } else {
            chain.doFilter(request, response);
        }
        }
}