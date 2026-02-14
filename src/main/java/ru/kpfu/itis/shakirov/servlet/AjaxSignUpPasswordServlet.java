package ru.kpfu.itis.shakirov.servlet;

import org.slf4j.LoggerFactory;
import ru.kpfu.itis.shakirov.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.invoke.MethodHandles;

@WebServlet(urlPatterns = "/ajax/sign_up_check_password")
public class AjaxSignUpPasswordServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/plain");
        LoggerFactory.getLogger(MethodHandles.lookup().lookupClass()).info("passwordCheckAjax");
        String password = req.getParameter("password");
        if (password == null || password.length() <5) {
            resp.getWriter().write("Password too short");
        }
    }
}
