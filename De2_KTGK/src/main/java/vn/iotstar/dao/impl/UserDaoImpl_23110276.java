package vn.iotstar.dao.impl;

import java.sql.*;
import vn.iotstar.config.DBConnection_23110276;
import vn.iotstar.dao.IUserDao_23110276;
import vn.iotstar.model.User_23110276;

public class UserDaoImpl_23110276 extends DBConnection_23110276 implements IUserDao_23110276 {

    @Override
    public User_23110276 findByEmail(String email) {
        String sql = "SELECT * FROM Users WHERE email=?";
        try (Connection conn = super.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User_23110276 u = new User_23110276();
                u.setId(rs.getInt("id"));
                u.setEmail(rs.getString("email"));
                u.setFullname(rs.getString("fullname"));
                u.setPhone(rs.getInt("phone"));
                u.setPasswd(rs.getString("passwd"));
                u.setIsAdmin(rs.getBoolean("is_admin"));
                return u;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void insert(User_23110276 u) {
        String sql = "INSERT INTO Users(email, fullname, phone, passwd, is_admin) VALUES (?,?,?,?,?)";
        try (Connection conn = super.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getEmail());
            ps.setString(2, u.getFullname());
            ps.setInt(3, u.getPhone() == null ? 0 : u.getPhone());
            ps.setString(4, u.getPasswd());
            ps.setBoolean(5, u.getIsAdmin() != null && u.getIsAdmin());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
