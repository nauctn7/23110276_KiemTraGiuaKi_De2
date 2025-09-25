package vn.iotstar.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;

public class Book_23110276 implements Serializable {
	
	private static final long serialVersionUID = 1L;
	 private Integer bookid;         // PK
	    private Integer isbn;           // INT (y đúc hình)
	    private String title;
	    private String publisher;
	    private BigDecimal price;       // DECIMAL(6,2)
	    private String description;     // TEXT -> String
	    private Date publishDate;       // DATE
	    private String coverImage;
	    private Integer quantity;
	    
	    private Integer authorId;

	    public Integer getAuthorId() {
	        return authorId;
	    }

	    public void setAuthorId(Integer authorId) {
	        this.authorId = authorId;
	    }

		public Book_23110276() {
			super();
		}
		public Integer getBookid() {
			return bookid;
		}
		public void setBookid(Integer bookid) {
			this.bookid = bookid;
		}
		public Integer getIsbn() {
			return isbn;
		}
		public void setIsbn(Integer isbn) {
			this.isbn = isbn;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getPublisher() {
			return publisher;
		}
		public void setPublisher(String publisher) {
			this.publisher = publisher;
		}
		public BigDecimal getPrice() {
			return price;
		}
		public void setPrice(BigDecimal price) {
			this.price = price;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public Date getPublishDate() {
			return publishDate;
		}
		public void setPublishDate(Date publishDate) {
			this.publishDate = publishDate;
		}
		public String getCoverImage() {
			return coverImage;
		}
		public void setCoverImage(String coverImage) {
			this.coverImage = coverImage;
		}
		public Integer getQuantity() {
			return quantity;
		}
		public void setQuantity(Integer quantity) {
			this.quantity = quantity;
		}
		@Override
		public String toString() {
			return "Book [bookid=" + bookid + ", isbn=" + isbn + ", title=" + title + ", publisher=" + publisher
					+ ", price=" + price + ", description=" + description + ", publishDate=" + publishDate
					+ ", coverImage=" + coverImage + ", quantity=" + quantity + "]";
		}

}
