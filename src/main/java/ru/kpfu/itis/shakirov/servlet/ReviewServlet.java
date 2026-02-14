package ru.kpfu.itis.shakirov.servlet;

import ru.kpfu.itis.shakirov.dao.impl.ReservationDaoImpl;
import ru.kpfu.itis.shakirov.dao.impl.ReviewDaoImpl;
import ru.kpfu.itis.shakirov.dao.impl.UserDaoImpl;
import ru.kpfu.itis.shakirov.dto.UserBookReservationDto;
import ru.kpfu.itis.shakirov.entity.Review;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "Reviews", urlPatterns = "/reviews")
public class ReviewServlet extends HttpServlet {

        @Override
        protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            HttpSession session = req.getSession();
            int role = 0;
            HttpSession httpSession = req.getSession();
            if (httpSession != null && httpSession.getAttribute("role") != null) {
                role = Integer.parseInt(httpSession.getAttribute("role").toString());
            }
            if(role == 0) resp.sendRedirect(req.getContextPath() + "/" + "main_page");
            Integer userId = 0;
            String userLogin = (String)session.getAttribute("user");
            Integer reviewUserId = -1;
            if (req.getParameter("userId") != null) { reviewUserId = Integer.parseInt(req.getParameter("userId"));}
            Integer reviewBookId = Integer.parseInt(req.getParameter("bookId"));
            String action = req.getParameter("action");
            if(userLogin != null ) {
                userId = new UserDaoImpl().getByLogin(userLogin).getId();
            }
            if(action.equals("delete") || action.equals("update")) {
                if (role == 2 || role == 3 || (userLogin != null && userId.equals(reviewUserId))) {
                    if(action.equals("delete")) {new ReviewDaoImpl().delete(reviewBookId, reviewUserId);}
                    if(action.equals("update")) {
                        String comment = req.getParameter("comment");
                        Review review = new Review(reviewBookId, userId, 5 , comment);
                        new ReviewDaoImpl().update(review);
                    }

                    resp.sendRedirect(req.getContextPath() + "/" + "main_page/%d".formatted(reviewBookId));
                }
                else resp.sendRedirect(req.getContextPath() + "/" + "main_page");
            }
            else if (action.equals("post")) {
                String comment = req.getParameter("comment");
                Review review = new Review(reviewBookId, userId, 5 , comment);
                new ReviewDaoImpl().save(review);
                resp.sendRedirect(req.getContextPath() + "/" + "main_page/%d".formatted(reviewBookId));
            }
            else resp.sendRedirect(req.getContextPath() + "/" + "main_page");
        }
}

