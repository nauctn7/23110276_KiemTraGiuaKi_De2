package vn.iotstar.controller.book;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import vn.iotstar.dao.impl.BookDaoImpl_23110276;
import vn.iotstar.model.Author_23110276;
import vn.iotstar.model.Book_23110276;
import vn.iotstar.service.IAuthorService_23110276;
import vn.iotstar.service.IBookService_23110276;
import vn.iotstar.service.impl.AuthorServiceImpl_23110276;
import vn.iotstar.service.impl.BookServiceImpl_23110276;

@WebServlet(urlPatterns = {"/admin/books"})
public class BookCrudController_23110276 extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IBookService_23110276 bookService = new BookServiceImpl_23110276();
    private IAuthorService_23110276 authorService = new AuthorServiceImpl_23110276();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
            	List<Author_23110276> authors = authorService.getAll(1, 1000); // lấy tất cả tác giả
                req.setAttribute("authors", authors);
                req.getRequestDispatcher("/views/book/crud/add.jsp").forward(req, resp);
                break;
            case "edit":
            	 int id = Integer.parseInt(req.getParameter("id"));
            	    Book_23110276 book = bookService.findById(id);
            	    req.setAttribute("book", book);

            	    List<Author_23110276> authors2 = authorService.getAll(1, 1000);
            	    req.setAttribute("authors", authors2);

            	    req.getRequestDispatcher("/views/book/crud/edit.jsp").forward(req, resp);
            	    break;
            default: // list
            	int page = 1, size = 5;
            	if (req.getParameter("page") != null) page = Integer.parseInt(req.getParameter("page"));
            	if (req.getParameter("size") != null) size = Integer.parseInt(req.getParameter("size"));

                List<Book_23110276> list = bookService.getAll(page, size);
                int total = bookService.count();
                int totalPages = (int) Math.ceil((double) total / size);
                req.setAttribute("size", size);

                req.setAttribute("list", list);
                req.setAttribute("page", page);
                req.setAttribute("totalPages", totalPages);
                req.getRequestDispatcher("/views/book/crud/index.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");

        try {
        	if ("add".equals(action)) {
        	    Book_23110276 b = new Book_23110276();
        	    b.setIsbn(Integer.parseInt(req.getParameter("isbn")));
        	    b.setTitle(req.getParameter("title"));
        	    b.setPublisher(req.getParameter("publisher"));
        	    b.setPrice(new BigDecimal(req.getParameter("price")));
        	    b.setDescription(req.getParameter("description"));
        	    b.setPublishDate(new SimpleDateFormat("yyyy-MM-dd").parse(req.getParameter("publish_date")));
        	    b.setCoverImage(req.getParameter("cover_image"));
        	    b.setQuantity(Integer.parseInt(req.getParameter("quantity")));
        	    b.setAuthorId(Integer.parseInt(req.getParameter("authorId"))); // nhận authorId

        	    bookService.insert(b); // service sẽ tự insert cả book và book_author
       

            } else if ("edit".equals(action)) {
                Book_23110276 b = new Book_23110276();
                b.setBookid(Integer.parseInt(req.getParameter("bookid")));
                b.setIsbn(Integer.parseInt(req.getParameter("isbn")));
                b.setTitle(req.getParameter("title"));
                b.setPublisher(req.getParameter("publisher"));
                b.setPrice(new BigDecimal(req.getParameter("price")));
                b.setDescription(req.getParameter("description"));
                b.setPublishDate(new SimpleDateFormat("yyyy-MM-dd").parse(req.getParameter("publish_date")));
                b.setCoverImage(req.getParameter("cover_image"));
                b.setQuantity(Integer.parseInt(req.getParameter("quantity")));
                bookService.update(b);
            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                bookService.delete(id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        resp.sendRedirect(req.getContextPath() + "/admin/books");
    }
}
