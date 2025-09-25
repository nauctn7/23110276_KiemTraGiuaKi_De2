package vn.iotstar.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import vn.iotstar.config.DBConnection_23110276;
import vn.iotstar.dao.IAuthorDao_23110276;
import vn.iotstar.model.Author_23110276;

public class AuthorDaoImpl_23110276 extends DBConnection_23110276 implements IAuthorDao_23110276 {

    @Override
    public void insert(Author_23110276 a) {
        String sql = "INSERT INTO author(author_name, date_of_birth) VALUES(?, ?)";
        try (Connection con = super.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getAuthorName());
            ps.setDate(2, a.getDateOfBirth());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Author_23110276 a) {
        String sql = "UPDATE author SET author_name=?, date_of_birth=? WHERE author_id=?";
        try (Connection con = super.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getAuthorName());
            ps.setDate(2, a.getDateOfBirth());
            ps.setInt(3, a.getAuthorId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM author WHERE author_id=?";
        try (Connection con = super.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Author_23110276 get(int id) {
        String sql = "SELECT author_id, author_name, date_of_birth FROM author WHERE author_id=?";
        try (Connection con = super.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Author_23110276 a = new Author_23110276();
                    a.setAuthorId(rs.getInt("author_id"));
                    a.setAuthorName(rs.getString("author_name"));
                    a.setDateOfBirth(rs.getDate("date_of_birth"));
                    return a;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Author_23110276> getAll(int page, int size) {
        List<Author_23110276> list = new ArrayList<>();
        String sql = "SELECT author_id, author_name, date_of_birth "
                   + "FROM author ORDER BY author_id DESC "
                   + "OFFSET (? - 1) * ? ROWS FETCH NEXT ? ROWS ONLY";
        try (Connection con = super.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, page);
            ps.setInt(2, size);
            ps.setInt(3, size);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Author_23110276 a = new Author_23110276();
                    a.setAuthorId(rs.getInt("author_id"));
                    a.setAuthorName(rs.getString("author_name"));
                    a.setDateOfBirth(rs.getDate("date_of_birth"));
                    list.add(a);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM author";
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
	public List<Author_23110276> search(String keyword) {
		List<Author_23110276> list = new ArrayList<>();
	    String sql = "SELECT * FROM author WHERE author_name LIKE ?";
	    try (Connection con = super.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	      ps.setString(1, "%" + keyword + "%");
	      try (ResultSet rs = ps.executeQuery()) {
	        while (rs.next()) {
	          Author_23110276 a = new Author_23110276();
	          a.setAuthorId(rs.getInt("author_id"));
	          a.setAuthorName(rs.getString("author_name"));
	          a.setDateOfBirth(rs.getDate("date_of_birth"));
	          list.add(a);
	        }
	      }
	    } catch (Exception e) { e.printStackTrace(); }
	    return list;
	}
	
}
