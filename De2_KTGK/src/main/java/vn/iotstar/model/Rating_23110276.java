package vn.iotstar.model;

import java.io.Serializable;

public class Rating_23110276 implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Integer userid;      // PK
	private Integer bookid;      // PK
	private Byte rating;         // TINYINT (1..5)
	private String reviewText;   // TEXT

	public Rating_23110276() {
		super();
	}

	public Integer getUserid() {
		return userid;
	}
	public void setUserid(Integer userid) {
		this.userid = userid;
	}

	public Integer getBookid() {
		return bookid;
	}
	public void setBookid(Integer bookid) {
		this.bookid = bookid;
	}

	public Byte getRating() {
		return rating;
	}
	public void setRating(Byte rating) {
		this.rating = rating;
	}

	public String getReviewText() {
		return reviewText;
	}
	public void setReviewText(String reviewText) {
		this.reviewText = reviewText;
	}

	@Override
	public String toString() {
		return "Rating [userid=" + userid + ", bookid=" + bookid 
			+ ", rating=" + rating + ", reviewText=" + reviewText + "]";
	}
}
