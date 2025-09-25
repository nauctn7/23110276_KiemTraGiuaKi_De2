package vn.iotstar.controller.admin;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import vn.iotstar.service.IBookService_23110276;
import vn.iotstar.service.impl.BookServiceImpl_23110276;

@WebServlet(urlPatterns = {"/admin/book-author-stats"})
public class BookAuthorStatsController_23110276 extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IBookService_23110276 bookService = new BookServiceImpl_23110276();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Object[]> stats = bookService.countAuthorsByBook();
        req.setAttribute("stats", stats);
        req.getRequestDispatcher("/views/book/author_stats.jsp").forward(req, resp);
    }
}
