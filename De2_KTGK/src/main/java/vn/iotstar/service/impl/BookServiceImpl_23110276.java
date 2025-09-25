package vn.iotstar.service.impl;

import java.util.List;

import vn.iotstar.dao.IBookDao_23110276;
import vn.iotstar.dao.impl.BookDaoImpl_23110276;
import vn.iotstar.model.Book_23110276;
import vn.iotstar.model.Rating_23110276;
import vn.iotstar.service.IBookService_23110276;

public class BookServiceImpl_23110276 implements IBookService_23110276 {
	
    private IBookDao_23110276 bookDao = new BookDaoImpl_23110276();

    @Override
    public List<Book_23110276> getAll(int page, int size) {
        return bookDao.getAll(page, size);
    }

    @Override
    public List<Book_23110276> finAll() {
        return bookDao.finAll();
    }

    @Override
    public Book_23110276 findById(int bookId) {
        return bookDao.findById(bookId);
    }

    @Override
    public int insert(Book_23110276 b) {
        int newId = bookDao.insert(b);
        if (newId > 0 && b.getAuthorId() != null) {
            bookDao.insertBookAuthor(newId, b.getAuthorId());
        }
        return newId; 
    }



    @Override
    public void update(Book_23110276 b) {
        bookDao.update(b);
    }

    @Override
    public void delete(int bookId) {
        bookDao.delete(bookId);
    }

    @Override
    public int count() {
        return bookDao.count();
    }

    @Override
    public Book_23110276 findDetail(int bookId) {
        return bookDao.findDetail(bookId);
    }

    @Override
    public List<Rating_23110276> getReviews(int bookId, int top) {
        return bookDao.getReviews(bookId, top);
    }

    @Override
    public int saveReview(Rating_23110276 r) {
        return bookDao.saveReview(r);
    }

    @Override
    public List<Object[]> findAllWithAuthors() {
        return bookDao.findAllWithAuthors();
    }


    @Override
    public List<Object[]> countAuthorsByBook() {
		return bookDao.countAuthorsByBook();
	}
}
