package dao;

import dto.UserDTO;
import db.PooledDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // 회원가입
    public boolean insertUser(UserDTO user)
    {
        String sql = "INSERT INTO users (user_id, password, name, role) VALUES (?, ?, ?, ?)";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))
        {

            pstmt.setString(1, user.getUserId());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getName());
            pstmt.setString(4, user.getRole());

            int result = pstmt.executeUpdate();
            return result > 0;

        }
        catch (Exception e)
        {
            System.out.println("insertUser 오류");
            e.printStackTrace();
            return false;
        }
    }


    // 로그인
    public UserDTO login(String userId, String password)
    {
        String sql = "SELECT * FROM users WHERE user_id = ? AND password = ?";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, userId);
            pstmt.setString(2, password);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new UserDTO(
                        rs.getString("user_id"),
                        rs.getString("password"),
                        rs.getString("name"),
                        rs.getString("role"),
                        rs.getString("created_at")
                );
            }

        }
        catch (Exception e)
        {
            System.out.println("login 오류");
            e.printStackTrace();
        }

        return null; // 로그인 실패
    }


    // ID로 사용자 단일 조회
    public UserDTO getUserById(String userId)
    {
        String sql = "SELECT * FROM users WHERE user_id = ?";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new UserDTO(
                        rs.getString("user_id"),
                        rs.getString("password"),
                        rs.getString("name"),
                        rs.getString("role"),
                        rs.getString("created_at")
                );
            }

        } catch (Exception e) {
            System.out.println("getUserById 오류");
            e.printStackTrace();
        }

        return null;
    }
}
