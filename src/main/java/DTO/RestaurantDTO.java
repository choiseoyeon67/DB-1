package dto;

public class RestaurantDTO
{

    //변수
    private int restaurantId;
    private String name;
    private String location;

    public RestaurantDTO() {}

    //생성자
    public RestaurantDTO(int restaurantId, String name, String location)
    {
        this.restaurantId = restaurantId;
        this.name = name;
        this.location = location;
    }

    //getter
    public int getRestaurantId()
    {
        return restaurantId;
    }
    public String getName()
    {
        return name;
    }
    public String getLocation()
    {
        return location;
    }

    //setter
    public void setRestaurantId(int restaurantId)
    {
        this.restaurantId = restaurantId;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setLocation(String location)
    {
        this.location = location;
    }
}

