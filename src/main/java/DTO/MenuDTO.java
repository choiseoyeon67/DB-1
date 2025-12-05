package dto;

public class MenuDTO {

    //변수
    private int menuId;
    private int restaurantId;
    private String menuName;
    private String category;

    public MenuDTO() {}

    //생성자
    public MenuDTO(int menuId, int restaurantId, String menuName, String category)
    {
        this.menuId = menuId;
        this.restaurantId = restaurantId;
        this.menuName = menuName;
        this.category = category;
    }


    //getter
    public int getMenuId()
    {
        return menuId;
    }
    public int getRestaurantId()
    {
        return restaurantId;
    }
    public String getCategory()
    {
        return category;
    }
    public String getMenuName()
    {
        return menuName;
    }

    //setter
    public void setMenuId(int menuId)
    {
        this.menuId = menuId;
    }
    public void setRestaurantId(int restaurantId)
    {
        this.restaurantId = restaurantId;
    }
    public void setMenuName(String menuName)
    {
        this.menuName = menuName;
    }
    public void setCategory(String category)
    {
        this.category = category;
    }
}
