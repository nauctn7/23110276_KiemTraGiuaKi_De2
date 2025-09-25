package vn.iotstar.service;

import java.util.List;

import vn.iotstar.model.Book_23110276;
import vn.iotstar.model.Rating_23110276;

public interface IBookService_23110276 {
	List<Book_23110276> getAll(int page, int size);
	List<Book_23110276> finAll();
	Book_23110276 findById(int bookId);
	 int insert(Book_23110276 b);
	 
	 
	void update(Book_23110276 b);
	void delete(int bookId);
	int count();
	Book_23110276 findDetail(int bookId);
	List<Rating_23110276> getReviews(int bookId, int top);
	int saveReview(Rating_23110276 r);

	List<Object[]> findAllWithAuthors();


    List<Object[]> countAuthorsByBook();
}
