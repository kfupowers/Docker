package ru.kpfu.itis.shakirov.servlet;

import ru.kpfu.itis.shakirov.dao.impl.BookDaoImpl;
import ru.kpfu.itis.shakirov.entity.Book;
import ru.kpfu.itis.shakirov.util.BookFileUploadUtil;
import ru.kpfu.itis.shakirov.util.UserFileUploadUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = "/add_book")
@MultipartConfig(
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 10 * 1024 * 1024
)
public class AddBookServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getParameter("action") != null && req.getParameter("action").equals("update")) {
            req.setAttribute("isUpdate", true);
            Integer bookId = Integer.parseInt(req.getParameter("bookId"));
            Book book = new BookDaoImpl().getById(bookId, 2);
            req.setAttribute("book", book);

        }
        req.getRequestDispatcher( "/add_book.ftl").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        if(session != null && ((Integer)session.getAttribute("role") == 2 || (Integer)session.getAttribute("role") == 3)) {
            if (req.getParameter("action").equals("create")) {
                String bookName = req.getParameter("book_name");
                String bookAuthor = req.getParameter("book_author");
                String bookDescription = req.getParameter("book_description");
                Integer bookCount = null;
                if (req.getParameter("book_count") != null) {
                    bookCount = Integer.parseInt(req.getParameter("book_count"));
                }
                Part part = req.getPart("book_photo");
                String bookPhotoPath = BookFileUploadUtil.upload(part);
                Integer bookId = new BookDaoImpl().save(new Book(bookName, bookAuthor, bookDescription, bookPhotoPath, bookCount, false));
                resp.sendRedirect(req.getContextPath() + "/" + "main_page/%d".formatted(bookId));
            }
            else if (req.getParameter("action").equals("delete")) {
                Integer bookId = Integer.parseInt(req.getParameter("bookId"));
                new BookDaoImpl().delete(bookId);
                resp.sendRedirect(req.getContextPath() + "/" +"main_page");
            }
            else if (req.getParameter("action").equals("publish")) {
                Integer bookId = Integer.parseInt(req.getParameter("bookId"));
                BookDaoImpl bookDao = new BookDaoImpl();
                Book book = bookDao.getById(bookId, 2);
                book.setPublished(true);
                bookDao.update(book);
                resp.sendRedirect(req.getContextPath() + "/" + "main_page/%d".formatted(bookId));
            }
            else if (req.getParameter("action").equals("update")) {
                Integer bookId = Integer.parseInt(req.getParameter("bookId"));
                String bookName = req.getParameter("book_name");
                String bookAuthor = req.getParameter("book_author");
                String bookDescription = req.getParameter("book_description");
                Integer bookCount = null;
                if (req.getParameter("book_count") != null) {
                    bookCount = Integer.parseInt(req.getParameter("book_count"));
                }
                Part part = req.getPart("book_photo");
                String bookPhotoPath = null;
                Book book = new BookDaoImpl().getById(bookId, 2);
                if (bookName == null) bookName = book.getName();
                if (bookAuthor == null) bookAuthor = book.getAuthor();
                if (bookDescription == null) bookDescription = book.getDescription();
                if (bookCount == null) bookCount = book.getBookCount();
                if (!(part.getSize() == 0 || part.getSubmittedFileName() == null || part.getSubmittedFileName().isEmpty())) {
                    bookPhotoPath = BookFileUploadUtil.upload(part);
                }
                if (bookPhotoPath == null) bookPhotoPath = book.getPhotoPath();
                new BookDaoImpl().update(new Book( bookId, bookName, bookAuthor, bookDescription, bookPhotoPath, bookCount, book.getPublished()));
                resp.sendRedirect(req.getContextPath() + "/" + "main_page/%d".formatted(bookId));
            }
        }
    }
}
