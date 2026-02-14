package ru.kpfu.itis.shakirov.servlet;

import ru.kpfu.itis.shakirov.dao.impl.BookDaoImpl;
import ru.kpfu.itis.shakirov.dao.impl.ReservationDaoImpl;
import ru.kpfu.itis.shakirov.dao.impl.ReviewDaoImpl;
import ru.kpfu.itis.shakirov.dto.ReviewDto;
import ru.kpfu.itis.shakirov.entity.Book;
import ru.kpfu.itis.shakirov.entity.Reservation;
import ru.kpfu.itis.shakirov.entity.Review;
import ru.kpfu.itis.shakirov.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "BookPage", urlPatterns = "/main_page/*")
public class BookServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String uri= req.getRequestURI();
        if (uri.lastIndexOf('/') != -1) {
            uri = uri.substring(uri.lastIndexOf('/') + 1);
        }
        Integer bookId = Integer.parseInt(uri);
        HttpSession httpSession = req.getSession();
        Book book;
        int role = 0;
        if (httpSession != null && httpSession.getAttribute("role") != null) {
            role = Integer.parseInt(httpSession.getAttribute("role").toString());
            book = new BookDaoImpl().getById(bookId, role);
        }
        else book = new BookDaoImpl().getById(bookId, 0);
        boolean isReservationExists = false;
        Integer userId = -1;
        if(httpSession != null && httpSession.getAttribute("user") != null) {
            userId =  new UserServiceImpl().getByLogin((String) httpSession.getAttribute("user")).getId();
            isReservationExists = new ReservationDaoImpl().isReservationExists(bookId, userId);
        }
        List<ReviewDto> reviews = new ReviewDaoImpl().findByBookId(bookId);
        boolean canComment = true;
        for (ReviewDto reviewDto : reviews) {
            if (reviewDto.getUserDto().getId().equals(userId)) {
                canComment = false;
                break;
            }
        }
        req.setAttribute("userId", userId);
        req.setAttribute("canComment", canComment);
        req.setAttribute("book", book);
        req.setAttribute("role", role );
        req.setAttribute("isReservationExists", isReservationExists);
        req.setAttribute("reviews", reviews);
        req.getRequestDispatcher( "/book_page.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String uri= req.getRequestURI();
        if (uri.lastIndexOf('/') != -1) {
            uri = uri.substring(uri.lastIndexOf('/') + 1);
        }
        int role = 0;
        HttpSession httpSession = req.getSession();
        if (httpSession.getAttribute("role") != null) {
            role = Integer.parseInt(httpSession.getAttribute("role").toString());
        }
        if (role == 0){
            resp.sendRedirect(req.getContextPath() + "/" + "login");
        }
        else if (role == 1){
            Integer bookId = Integer.parseInt(uri);
            String login = httpSession.getAttribute("user").toString();
            new ReservationDaoImpl().save(bookId, new UserServiceImpl().getByLogin(login).getId());
            resp.sendRedirect(req.getContextPath() + "/" + "main_page/%d".formatted(bookId));
        }
        else if (role == 2){
            resp.sendRedirect(req.getContextPath() + "/" + "main_page");
        }
    }

}
