package dao;

import dto.RestaurantDTO;
import db.PooledDataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RestaurantDAO
{

    // 전체 식당 목록 불러오기
    public List<RestaurantDTO> getAllRestaurants()
    {
        List<RestaurantDTO> list = new ArrayList<>();

        String sql = "SELECT * FROM restaurants";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                list.add(new RestaurantDTO(
                        rs.getInt("restaurant_id"),
                        rs.getString("name"),
                        rs.getString("location")
                ));
            }

        }
        catch (Exception e)
        {
            System.out.println("getAllRestaurants 오류");
            e.printStackTrace();
        }

        return list;
    }
}
