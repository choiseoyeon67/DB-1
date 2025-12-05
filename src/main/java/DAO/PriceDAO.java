package dao;

import dto.PriceDTO;
import db.PooledDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PriceDAO
{

    public PriceDTO getPriceByMenuId(int menuId)
    {
        String sql = "SELECT * FROM prices WHERE menu_id = ?";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))
        {

            pstmt.setInt(1, menuId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new PriceDTO(
                        rs.getInt("price_id"),
                        rs.getInt("menu_id"),
                        rs.getInt("price")
                );
            }

        }
        catch (Exception e)
        {
            System.out.println("getPriceByMenuId 오류");
            e.printStackTrace();
        }

        return null;
    }
}
