package dao;

import dto.MenuDTO;
import db.PooledDataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuDAO
{

    public List<MenuDTO> getMenusByRestaurant(int restaurantId)
    {
        List<MenuDTO> list = new ArrayList<>();

        String sql = "SELECT * FROM menus WHERE restaurant_id = ?";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))
        {

            pstmt.setInt(1, restaurantId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new MenuDTO(
                        rs.getInt("menu_id"),
                        rs.getInt("restaurant_id"),
                        rs.getString("menu_name"),
                        rs.getString("category")
                ));
            }

        }
        catch (Exception e)
        {
            System.out.println("getMenusByRestaurant 오류");
            e.printStackTrace();
        }

        return list;
    }
}
