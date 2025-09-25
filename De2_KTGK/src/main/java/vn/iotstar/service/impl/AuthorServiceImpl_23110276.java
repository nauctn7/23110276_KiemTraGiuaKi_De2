package vn.iotstar.service.impl;

import java.util.List;

import vn.iotstar.dao.IAuthorDao_23110276;
import vn.iotstar.dao.impl.AuthorDaoImpl_23110276;
import vn.iotstar.model.Author_23110276;
import vn.iotstar.service.IAuthorService_23110276;

public class AuthorServiceImpl_23110276 implements IAuthorService_23110276 {

    private IAuthorDao_23110276 authorDao = new AuthorDaoImpl_23110276();

    @Override
    public void insert(Author_23110276 a) {
        authorDao.insert(a);
    }

    @Override
    public void update(Author_23110276 a) {
        authorDao.update(a);
    }

    @Override
    public void delete(int id) {
        authorDao.delete(id);
    }

    @Override
    public Author_23110276 get(int id) {
        return authorDao.get(id);
    }

    @Override
    public List<Author_23110276> getAll(int page, int size) {
        return authorDao.getAll(page, size);
    }

    @Override
    public int count() {
        return authorDao.count();
    }

    @Override
    public List<Author_23110276> search(String keyword) {
        return authorDao.search(keyword);
    }
}
