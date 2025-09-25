package vn.iotstar.model;

import java.io.Serializable;
import java.sql.Date;

public class Author_23110276 implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Integer authorId;     // PK
	private String authorName;
	private Date dateOfBirth;     // DATE

	public Author_23110276() {
		super();
	}

	public Integer getAuthorId() {
		return authorId;
	}
	public void setAuthorId(Integer authorId) {
		this.authorId = authorId;
	}

	public String getAuthorName() {
		return authorName;
	}
	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public Date getDateOfBirth() {
		return dateOfBirth;
	}
	public void setDateOfBirth(Date dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	@Override
	public String toString() {
		return "Author [authorId=" + authorId + ", authorName=" + authorName 
			+ ", dateOfBirth=" + dateOfBirth + "]";
	}
}
