package vn.iotstar.controller.book;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import vn.iotstar.model.Book_23110276;
import vn.iotstar.model.Rating_23110276;
import vn.iotstar.service.IBookService_23110276;
import vn.iotstar.service.impl.BookServiceImpl_23110276;

@WebServlet(urlPatterns = {"/book/detail"})
public class BookDetailController_23110276 extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IBookService_23110276 bookService = new BookServiceImpl_23110276();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Book_23110276 book = bookService.findDetail(id);
        List<Rating_23110276> reviews = bookService.getReviews(id, 10);

        req.setAttribute("book", book);
        req.setAttribute("reviews", reviews);
        req.getRequestDispatcher("/views/book/detail.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int bookId = Integer.parseInt(req.getParameter("bookid"));
        int userId = Integer.parseInt(req.getParameter("userid"));
        byte rating = Byte.parseByte(req.getParameter("rating"));
        String review = req.getParameter("review");

        Rating_23110276 r = new Rating_23110276();
        r.setBookid(bookId);
        r.setUserid(userId);
        r.setRating(rating);
        r.setReviewText(review);

        bookService.saveReview(r);
        resp.sendRedirect(req.getContextPath() + "/book/detail?id=" + bookId);
    }
}
