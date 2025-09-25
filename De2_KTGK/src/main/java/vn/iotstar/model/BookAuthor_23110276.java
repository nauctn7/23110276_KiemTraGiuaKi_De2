package vn.iotstar.model;

import java.io.Serializable;

public class BookAuthor_23110276 implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Integer bookid;     // FK -> books
	private Integer authorId;   // FK -> author

	public BookAuthor_23110276() {
		super();
	}

	public Integer getBookid() {
		return bookid;
	}
	public void setBookid(Integer bookid) {
		this.bookid = bookid;
	}

	public Integer getAuthorId() {
		return authorId;
	}
	public void setAuthorId(Integer authorId) {
		this.authorId = authorId;
	}

	@Override
	public String toString() {
		return "BookAuthor [bookid=" + bookid + ", authorId=" + authorId + "]";
	}
}
