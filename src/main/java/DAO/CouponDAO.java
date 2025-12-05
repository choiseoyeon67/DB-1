package dao;

import dto.CouponDTO;
import db.PooledDataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CouponDAO {

    // 사용자 보유 쿠폰 조회
    public List<CouponDTO> getCouponsByUser(String userId)
    {
        List<CouponDTO> list = new ArrayList<>();

        String sql = "SELECT * FROM coupons WHERE user_id = ?";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new CouponDTO(
                        rs.getInt("coupon_id"),
                        rs.getString("user_id"),
                        rs.getInt("menu_id"),
                        rs.getInt("discount"),
                        rs.getBoolean("used"),
                        rs.getString("created_at")
                ));
            }

        }
        catch (Exception e)
        {
            System.out.println("getCouponsByUser 오류");
            e.printStackTrace();
        }

        return list;
    }

    // 쿠폰 사용 처리
    public boolean useCoupon(int couponId)
    {
        String sql = "UPDATE coupons SET used = true WHERE coupon_id = ?";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))
        {

            pstmt.setInt(1, couponId);
            return pstmt.executeUpdate() > 0;

        }
        catch (Exception e)
        {
            System.out.println("useCoupon 오류");
            e.printStackTrace();
        }

        return false;
    }
}
