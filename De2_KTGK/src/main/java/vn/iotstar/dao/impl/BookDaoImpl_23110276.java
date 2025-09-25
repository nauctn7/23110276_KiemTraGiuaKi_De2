package vn.iotstar.dao.impl;

import java.util.List;

import java.sql.*;
import java.sql.Date;
import java.util.*;

import vn.iotstar.config.DBConnection_23110276;
import vn.iotstar.dao.IBookDao_23110276;
import vn.iotstar.model.Book_23110276;
import vn.iotstar.model.Rating_23110276;


public class BookDaoImpl_23110276 extends DBConnection_23110276 implements IBookDao_23110276 {

	@Override
	public List<Book_23110276> getAll(int page, int size) {
	    List<Book_23110276> list = new ArrayList<>();
	    String sql = "SELECT * FROM dbo.Books ORDER BY bookid DESC " +
	                 "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
	    try (Connection con = super.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        int offset = (page - 1) * size;
	        ps.setInt(1, offset);
	        ps.setInt(2, size);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                Book_23110276 b = new Book_23110276();
	                b.setBookid(rs.getInt("bookid"));
	                b.setIsbn(rs.getInt("isbn"));
	                b.setTitle(rs.getString("title"));
	                b.setPublisher(rs.getString("publisher"));
	                b.setPrice(rs.getBigDecimal("price"));
	                b.setDescription(rs.getString("description"));
	                b.setPublishDate(rs.getDate("publish_date"));
	                b.setCoverImage(rs.getString("cover_image"));
	                b.setQuantity(rs.getInt("quantity"));
	                list.add(b);
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}


	@Override
	public List<Book_23110276> finAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Book_23110276 findById(int bookId) {
		 String sql = "SELECT * FROM books WHERE bookid=?";
	        try (Connection con = super.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, bookId);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    Book_23110276 b = new Book_23110276();
	                    b.setBookid(rs.getInt("bookid"));
	                    b.setIsbn(rs.getInt("isbn"));
	                    b.setTitle(rs.getString("title"));
	                    b.setPublisher(rs.getString("publisher"));
	                    b.setPrice(rs.getBigDecimal("price"));
	                    b.setDescription(rs.getString("description"));
	                    b.setPublishDate(rs.getDate("publish_date"));
	                    b.setCoverImage(rs.getString("cover_image"));
	                    b.setQuantity(rs.getInt("quantity"));
	                    return b;
	                }
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	}

	@Override
	public int insert(Book_23110276 b) {
	    String sql = "INSERT INTO books(isbn,title,publisher,price,description,publish_date,cover_image,quantity) "
	               + "OUTPUT INSERTED.bookid VALUES(?,?,?,?,?,?,?,?)";
	    try (Connection con = super.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, b.getIsbn());
	        ps.setString(2, b.getTitle());
	        ps.setString(3, b.getPublisher());
	        ps.setBigDecimal(4, b.getPrice());
	        ps.setString(5, b.getDescription());
	        ps.setDate(6, new java.sql.Date(b.getPublishDate().getTime()));
	        ps.setString(7, b.getCoverImage());
	        ps.setInt(8, b.getQuantity());

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1); // bookid mới
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return -1;
	}

	public void insertBookAuthor(int bookid, int authorId) {
	    String sql = "INSERT INTO book_author(bookid, author_id) VALUES(?,?)";
	    try (Connection con = super.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, bookid);
	        ps.setInt(2, authorId);
	        ps.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public void update(Book_23110276 b) {
		String sql = "UPDATE books SET isbn=?, title=?, publisher=?, price=?, description=?, publish_date=?, cover_image=?, quantity=? WHERE bookid=?";
        try (Connection con = super.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, b.getIsbn());
            ps.setString(2, b.getTitle());
            ps.setString(3, b.getPublisher());
            ps.setBigDecimal(4, b.getPrice());
            ps.setString(5, b.getDescription());
            ps.setDate(6, new java.sql.Date(b.getPublishDate().getTime()));
            ps.setString(7, b.getCoverImage());
            ps.setInt(8, b.getQuantity());
            ps.setInt(9, b.getBookid());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
		
	}

	@Override
	public void delete(int bookId) {
		 String sql = "DELETE FROM books WHERE bookid=?";
	        try (Connection con = super.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, bookId);
	            ps.executeUpdate();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
		
	}

	@Override
	public int count() {
		 String sql = "SELECT COUNT(*) FROM books";
	        try (Connection con = super.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) return rs.getInt(1);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return 0;
	}

	@Override
	public Book_23110276 findDetail(int bookId) {
	    String sql = "SELECT b.bookid, b.isbn, b.title, b.publisher, b.publish_date, b.quantity, b.cover_image, b.description, " +
	                 "STUFF((SELECT ', ' + a.author_name " +
	                 "       FROM book_author ba JOIN author a ON a.author_id = ba.author_id " +
	                 "       WHERE ba.bookid = b.bookid " +
	                 "       FOR XML PATH(''), TYPE).value('.', 'NVARCHAR(MAX)'),1,2,'') AS authors " +
	                 "FROM books b WHERE b.bookid = ?";
	    try (Connection con = super.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, bookId);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            Book_23110276 b = new Book_23110276();
	            b.setBookid(rs.getInt("bookid"));
	            b.setIsbn(rs.getInt("isbn"));
	            b.setTitle(rs.getString("title"));
	            b.setPublisher(rs.getString("publisher"));
	            b.setPublishDate(rs.getDate("publish_date"));
	            b.setQuantity(rs.getInt("quantity"));
	            b.setCoverImage(rs.getString("cover_image"));
	            b.setDescription(rs.getString("authors"));
	            return b;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	@Override
	public List<Rating_23110276> getReviews(int bookId, int top) {
	    List<Rating_23110276> list = new ArrayList<>();
	    String sql = "SELECT TOP (?) r.userid, r.bookid, r.rating, r.review_text, u.fullname " +
	                 "FROM rating r JOIN users u ON r.userid=u.id " +
	                 "WHERE r.bookid=? ORDER BY r.userid DESC";
	    try (Connection con = super.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, top);
	        ps.setInt(2, bookId);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Rating_23110276 r = new Rating_23110276();
	            r.setUserid(rs.getInt("userid"));
	            r.setBookid(rs.getInt("bookid"));
	            r.setRating(rs.getByte("rating"));
	            r.setReviewText(rs.getString("review_text"));
	            // nếu bạn muốn hiện fullname → thêm field fullname vào Rating hoặc dùng map
	            list.add(r);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	@Override
	public int saveReview(Rating_23110276 r) {
	    String sql = "INSERT INTO rating(userid, bookid, rating, review_text) VALUES(?,?,?,?)";
	    try (Connection con = super.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setInt(1, r.getUserid());
	        ps.setInt(2, r.getBookid());
	        ps.setByte(3, r.getRating());
	        ps.setString(4, r.getReviewText());
	        return ps.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return 0;
	}

	
	@Override
	public List<Object[]> findAllWithAuthors() {
		List<Object[]> list = new ArrayList<>();
	    String sql =
	        "SELECT b.bookid, b.title, b.isbn, b.publisher, b.publish_date, " +
	        "       b.quantity, b.cover_image, a.author_name " +
	        "FROM   Books b " +
	        "JOIN   Book_Author ba ON b.bookid = ba.bookid " +
	        "JOIN   Author a ON ba.author_id = a.author_id " +
	        "ORDER BY a.author_name, b.title";   // 👈 Sắp xếp theo tên tác giả
	    try (Connection conn = super.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	        while (rs.next()) {
	            Object[] row = new Object[8];
	            row[0] = rs.getInt("bookid");
	            row[1] = rs.getString("title");
	            row[2] = rs.getInt("isbn");
	            row[3] = rs.getString("publisher");
	            row[4] = rs.getDate("publish_date");
	            row[5] = rs.getInt("quantity");
	            row[6] = rs.getString("cover_image");
	            row[7] = rs.getString("author_name");
	            list.add(row);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;	}

	//đếm sach
	@Override
	public List<Object[]> countAuthorsByBook() {
	    List<Object[]> list = new ArrayList<>();
	    String sql = "SELECT b.bookid, b.title, COUNT(ba.author_id) AS total_authors " +
	                 "FROM Books b " +
	                 "LEFT JOIN Book_Author ba ON b.bookid = ba.bookid " +
	                 "GROUP BY b.bookid, b.title";
	    try (Connection conn = super.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	        while (rs.next()) {
	            Object[] row = new Object[3];
	            row[0] = rs.getInt("bookid");
	            row[1] = rs.getString("title");
	            row[2] = rs.getInt("total_authors");
	            list.add(row);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

}
