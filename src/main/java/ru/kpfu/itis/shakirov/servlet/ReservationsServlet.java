package ru.kpfu.itis.shakirov.servlet;

import ru.kpfu.itis.shakirov.dao.impl.ReservationDaoImpl;
import ru.kpfu.itis.shakirov.dao.impl.UserDaoImpl;
import ru.kpfu.itis.shakirov.dto.UserBookReservationDto;
import ru.kpfu.itis.shakirov.service.UserService;
import ru.kpfu.itis.shakirov.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "Reservations", urlPatterns = "/reservations")
public class ReservationsServlet extends HttpServlet {

        @Override
        protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            HttpSession session = req.getSession();
            int role = 0;
            HttpSession httpSession = req.getSession();
            if (httpSession.getAttribute("role") != null) {
                role = Integer.parseInt(httpSession.getAttribute("role").toString());
            }
            List<UserBookReservationDto> userBookReservationDtos = null;
            if (role == 2 || role == 3) {
                if(req.getParameter("userId") == null && req.getParameter("bookId") == null) {
                    userBookReservationDtos = new ReservationDaoImpl().getAll();
                }
                else if (req.getParameter("userId") != null) {
                    userBookReservationDtos = new ReservationDaoImpl().findByUserId(Integer.parseInt(req.getParameter("userId")));
                }
                else if (req.getParameter("bookId") != null) {
                    userBookReservationDtos = new ReservationDaoImpl().findByBookId(Integer.parseInt(req.getParameter("bookId")));
                }
                req.setAttribute("reservations", userBookReservationDtos);
                req.getRequestDispatcher(   "/reservations.ftl").forward(req, resp);
            }
            else if (role == 1) {
                userBookReservationDtos = new ReservationDaoImpl().findByUserId(new UserDaoImpl().getByLogin(
                        (String) session.getAttribute("user")).getId());
                req.setAttribute("reservations", userBookReservationDtos);
                req.getRequestDispatcher("/reservations.ftl").forward(req, resp);
            }
            else resp.sendRedirect(req.getContextPath() + "/" + "login");
        }
}

