package ru.kpfu.itis.shakirov.servlet;

import ru.kpfu.itis.shakirov.service.impl.UserServiceImpl;
import ru.kpfu.itis.shakirov.util.UserFileUploadUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "SignUp", urlPatterns = "/sign_up")
@MultipartConfig(
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024
)
public class SignUpServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        req.getRequestDispatcher( "/sign_up.ftl").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // registration
        String login = req.getParameter("login");
        String password = req.getParameter("password");
        String name = req.getParameter("name");
        String lastname = req.getParameter("lastname");
        if (lastname == null) { lastname = " ";}
        if (name == null) { lastname = " ";}
        Part part = req.getPart("file");
        String photopath;
        if (part.getSize() == 0 || part.getSubmittedFileName() == null || part.getSubmittedFileName().isEmpty()) {
            photopath = "tmp/users/50/Reader.jpg";
        } else {
            photopath = UserFileUploadUtil.upload(part);
        }
        if (new UserServiceImpl().signUp(login, password, name, lastname, photopath, 1)) {
            // logic to authenticate user

            // session
            HttpSession httpSession = req.getSession();
            httpSession.setAttribute("user", login);
            int role =new UserServiceImpl().getByLogin(login).getRole();
            httpSession.setAttribute("role", role);
            httpSession.setAttribute("avatarPhotoPath", photopath);
            httpSession.setMaxInactiveInterval(60 * 60);

            // cookie
            Cookie cookie = new Cookie("user", login);
            cookie.setMaxAge(24 * 60 * 60);

            resp.addCookie(cookie);

            resp.sendRedirect(req.getContextPath() + "/" + "main_page");

        } else {
            req.getRequestDispatcher(  "/bad_sign_up.ftl").forward(req,resp);
        }
    }
}
