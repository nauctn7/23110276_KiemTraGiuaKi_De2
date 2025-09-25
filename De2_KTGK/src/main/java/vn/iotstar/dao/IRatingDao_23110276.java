package vn.iotstar.dao;
import java.util.List;
import vn.iotstar.model.Rating_23110276;
public interface IRatingDao_23110276 {
    List<Rating_23110276> getByBook(int bookId, int top);
    int upsert(Rating_23110276 r);
    void delete(int userId, int bookId);
}