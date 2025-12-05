package dao;

import dto.PaymentHistoryDTO;
import db.PooledDataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    // 결제 저장
    public boolean insertPayment(PaymentHistoryDTO pay)
    {
        String sql = "INSERT INTO payment_history (user_id, menu_id, price) VALUES (?, ?, ?)";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))
        {

            pstmt.setString(1, pay.getUserId());
            pstmt.setInt(2, pay.getMenuId());
            pstmt.setInt(3, pay.getPrice());

            return pstmt.executeUpdate() > 0;

        }
        catch (Exception e)
        {
            System.out.println("insertPayment 오류");
            e.printStackTrace();
        }

        return false;
    }


    // user_id 기준 결제 목록 조회
    public List<PaymentHistoryDTO> getPaymentsByUser(String userId) {
        List<PaymentHistoryDTO> list = new ArrayList<>();

        String sql = "SELECT * FROM payment_history WHERE user_id = ? ORDER BY purchased_at DESC";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new PaymentHistoryDTO(
                        rs.getInt("payment_id"),
                        rs.getString("user_id"),
                        rs.getInt("menu_id"),
                        rs.getInt("price"),
                        rs.getString("purchased_at")
                ));
            }

        } catch (Exception e) {
            System.out.println("getPaymentsByUser 오류");
            e.printStackTrace();
        }

        return list;
    }
}
