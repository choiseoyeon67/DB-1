package dto;

public class PaymentHistoryDTO {

    private int paymentId;
    private String userId;
    private int menuId;
    private int price;
    private String purchasedAt;

    public PaymentHistoryDTO() {}

    public PaymentHistoryDTO(int paymentId, String userId, int menuId, int price, String purchasedAt) {
        this.paymentId = paymentId;
        this.userId = userId;
        this.menuId = menuId;
        this.price = price;
        this.purchasedAt = purchasedAt;
    }

    // getter / setter


//getter
    public int getPrice()
    {
        return price;
    }
    public int getMenuId()
    {
        return menuId;
    }
    public int getPaymentId()
    {
        return paymentId;
    }
    public String getUserId()
    {
        return userId;
    }
    public String getPurchasedAt()
    {
        return purchasedAt;
    }

    //setter
    public void setPaymentId(int paymentId)
    {
        this.paymentId = paymentId;
    }
    public void setUserId(String userId)
    {
        this.userId = userId;
    }
    public void setPrice(int price)
    {
        this.price = price;
    }
    public void setPhurchasedAt(String purchasedAt)
    {
        this.purchasedAt = purchasedAt;
    }


}
