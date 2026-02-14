package ru.kpfu.itis.shakirov.servlet;

import ru.kpfu.itis.shakirov.dao.impl.ReservationDaoImpl;
import ru.kpfu.itis.shakirov.dto.DateDto;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;

@WebServlet(urlPatterns = "/ajax/action")
public class ReservationActionServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int role = 0;
        HttpSession httpSession = req.getSession();
        if (httpSession.getAttribute("role") != null) {
            role = Integer.parseInt(httpSession.getAttribute("role").toString());
        }
        if (role == 2 || role == 3) {
            int userId = Integer.parseInt(req.getParameter("userId"));
            int bookId = Integer.parseInt(req.getParameter("bookId"));
            String action = req.getParameter("actionType");
            if (action.equals("receive")  ) {
                DateDto dateDto = new ReservationDaoImpl().receivedBook(bookId, userId);
                resp.getWriter().write("%s&%s".formatted(dateDto.getReceiveDate(), dateDto.getPlannedReturnDate()));
            }
            else if (action.equals("extend")) {
                Date date = new ReservationDaoImpl().extendReturn(bookId,userId);
                resp.getWriter().write(String.valueOf(date));
            }
            else if (action.equals("return")) {
                Date date = new ReservationDaoImpl().returnedBook(bookId,userId);
                resp.getWriter().write(String.valueOf(date));
            }
        }
    }
}
