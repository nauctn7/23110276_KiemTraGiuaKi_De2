package vn.iotstar.dao;
import java.util.List;
import vn.iotstar.model.BookAuthor_23110276;
public interface IBookAuthorDao_23110276 {
    void insert(BookAuthor_23110276 ba);
    void delete(int bookId, int authorId);
    List<BookAuthor_23110276> getByBook(int bookId);
}