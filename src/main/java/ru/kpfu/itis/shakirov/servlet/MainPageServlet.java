package ru.kpfu.itis.shakirov.servlet;

import ru.kpfu.itis.shakirov.dao.impl.BookDaoImpl;
import ru.kpfu.itis.shakirov.dto.UserDto;
import ru.kpfu.itis.shakirov.entity.Book;
import ru.kpfu.itis.shakirov.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "MainPage", urlPatterns = "/main_page")
public class MainPageServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        HttpSession httpSession = req.getSession();
        List<Book> books;
        if (httpSession.getAttribute("role") != null) {
            books = new BookDaoImpl().getAll((Integer) httpSession.getAttribute("role"));
        }
        else books = new BookDaoImpl().getAll(0);
        req.setAttribute("books", books);
        req.getRequestDispatcher( "/main_page.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String search = req.getParameter("search");
        HttpSession httpSession = req.getSession();
        List<Book> books;
        if (httpSession.getAttribute("role") != null) {
            books = new BookDaoImpl().getWithSearch((Integer) httpSession.getAttribute("role"), search);
        }
        else books = new BookDaoImpl().getWithSearch(0, search);
        req.setAttribute("books", books);
        req.getRequestDispatcher(  "/main_page.ftl").forward(req, resp);
    }


}
