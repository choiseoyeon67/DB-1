package dao;

import dto.MenuImageDTO;
import db.PooledDataSource;

import java.sql.*;

public class ImageDAO {

    // 이미지 저장
    public boolean insertImage(MenuImageDTO img)
    {
        String sql = "INSERT INTO menu_images (menu_id, image_data) VALUES (?, ?)";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, img.getMenuId());
            pstmt.setBytes(2, img.getImageData());

            return pstmt.executeUpdate() > 0;

        }
        catch (Exception e)
        {
            System.out.println("insertImage 오류");
            e.printStackTrace();
        }

        return false;
    }

    // 메뉴의 이미지 조회
    public MenuImageDTO getImageByMenuId(int menuId)
    {
        String sql = "SELECT * FROM menu_images WHERE menu_id = ?";

        try (Connection conn = PooledDataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, menuId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next())
            {
                return new MenuImageDTO(
                        rs.getInt("img_id"),
                        rs.getInt("menu_id"),
                        rs.getBytes("image_data")
                );
            }

        }
        catch (Exception e)
        {
            System.out.println("getImageByMenuId 오류");
            e.printStackTrace();
        }

        return null;
    }
}
