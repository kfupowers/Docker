package ru.kpfu.itis.shakirov.servlet;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.kpfu.itis.shakirov.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.lang.invoke.MethodHandles;


@WebServlet(name = "Login", urlPatterns = "/login")
public class LoginServlet extends HttpServlet {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        req.getRequestDispatcher( "/login.ftl").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String login = req.getParameter("login");
        String password = req.getParameter("password");
        LOGGER.info("login: " + login);
        if (new UserServiceImpl().getByLoginAndPassword(login, password)) {
            // logic to authenticate user

            // session
            HttpSession httpSession = req.getSession();
            httpSession.setAttribute("user", login);
            int role =new UserServiceImpl().getByLogin(login).getRole();
            httpSession.setAttribute("role", role);
            httpSession.setMaxInactiveInterval(60 * 60);
            httpSession.setAttribute("avatarPhotoPath", new UserServiceImpl().getByLogin(login).getPhotoPath());
            // cookie
            Cookie cookie = new Cookie("user", login);
            cookie.setMaxAge(24 * 60 * 60);

            resp.addCookie(cookie);

            resp.sendRedirect(req.getContextPath() + "/" + "main_page");
        } else {
            resp.sendRedirect(req.getContextPath() + "/" + "login");
        }
    }

}
