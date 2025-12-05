package dto;

import db.PooledDataSource;
import dto.MenuScheduleDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuScheduleDAO {

    // 특정 식당 + 날짜 기반 스케줄 조회
    public List<MenuScheduleDTO> getSchedule(int restaurantId, String date) {
        List<MenuScheduleDTO> list = new ArrayList<>();

        String sql = "SELECT * FROM menu_schedule WHERE restaurant_id = ? AND date = ? ORDER BY time_id";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, restaurantId);
            pstmt.setString(2, date);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new MenuScheduleDTO(
                        rs.getInt("schedule_id"),
                        rs.getInt("restaurant_id"),
                        rs.getInt("menu_id"),
                        rs.getInt("time_id"),
                        rs.getString("date")
                ));
            }

        } catch (Exception e) {
            System.out.println("getSchedule 오류");
            e.printStackTrace();
        }

        return list;
    }


    // 스케줄 추가
    public boolean insertSchedule(MenuScheduleDTO dto) {
        String sql = "INSERT INTO menu_schedule (restaurant_id, menu_id, time_id, date) VALUES (?, ?, ?, ?)";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))
        {

            pstmt.setInt(1, dto.getRestaurantId());
            pstmt.setInt(2, dto.getMenuId());
            pstmt.setInt(3, dto.getTimeId());
            pstmt.setString(4, dto.getDate());

            return pstmt.executeUpdate() > 0;

        }
        catch (Exception e)
        {
            System.out.println("insertSchedule 오류");
            e.printStackTrace();
        }

        return false;
    }
}
