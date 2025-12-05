package dto;

public class MenuScheduleDTO {

    private int scheduleId;
    private int restaurantId;
    private int menuId;
    private int timeId;
    private String date;

    public MenuScheduleDTO() {}

    public MenuScheduleDTO(int scheduleId, int restaurantId, int menuId, int timeId, String date) {
        this.scheduleId = scheduleId;
        this.restaurantId = restaurantId;
        this.menuId = menuId;
        this.timeId = timeId;
        this.date = date;
    }

    // getters & setters
    public int getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(int scheduleId) {
        this.scheduleId = scheduleId;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public int getTimeId() {
        return timeId;
    }

    public void setTimeId(int timeId) {
        this.timeId = timeId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
