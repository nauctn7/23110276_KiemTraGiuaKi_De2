package vn.iotstar.service;

import java.util.List;
import vn.iotstar.model.Author_23110276;

public interface IAuthorService_23110276 {
    void insert(Author_23110276 a);
    void update(Author_23110276 a);
    void delete(int id);
    Author_23110276 get(int id);
    List<Author_23110276> getAll(int page, int size);
    int count();
    List<Author_23110276> search(String keyword);   // thêm mới
}
