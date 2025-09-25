package vn.iotstar.controller.book;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import vn.iotstar.service.IBookService_23110276;
import vn.iotstar.service.impl.BookServiceImpl_23110276;

@WebServlet(urlPatterns = {"/books"})
public class BookListByAuthorController_23110276 extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IBookService_23110276 bookService = new BookServiceImpl_23110276();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Object[]> list = bookService.findAllWithAuthors();
        req.setAttribute("list", list);
        req.getRequestDispatcher("/views/book/list.jsp").forward(req, resp);
    }
}
