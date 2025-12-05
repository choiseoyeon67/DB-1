package dto;

public class PriceDTO
{
    //변수
    private int priceId;
    private int menuId;
    private int price;

    public PriceDTO() {}

    //생성자
    public PriceDTO(int priceId, int menuId, int price) {
        this.priceId = priceId;
        this.menuId = menuId;
        this.price = price;
    }

    //getter
    public int getPriceId()
    {
        return priceId;
    }
    public int getMenuId()
    {
        return menuId;
    }
    public int getPrice()
    {
        return price;
    }

    //setter
    public void setPriceId(int priceId)
    {
        this.priceId = priceId;
    }
    public void setMenuId(int menuId)
    {
        this.menuId = menuId;
    }
    public void setPrice(int price)
    {
        this.price = price;
    }
}
