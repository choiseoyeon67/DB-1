package dto;

public class CouponDTO {

    private int couponId;
    private String userId;
    private int menuId;
    private int discount;
    private boolean used;
    private String createdAt;

    public CouponDTO() {}

    //생성자
    public CouponDTO(int couponId, String userId, int menuId, int discount, boolean used, String createdAt)
    {
        this.couponId = couponId;
        this.userId = userId;
        this.menuId = menuId;
        this.discount = discount;
        this.used = used;
        this.createdAt = createdAt;
    }

    //getter
    public int getCouponId()
    {
        return couponId;
    }
    public String getUserId()
    {
        return userId;
    }
    public int getMenuId()
    {
        return menuId;
    }
    public int getDiscount()
    {
        return discount;
    }
    public String getCreatedAt()
    {
        return createdAt;
    }

    //setter
    public void setCouponId(int couponId)
    {
        this.couponId = couponId;
    }
    public void setUserId(String userId)
    {
        this.userId = userId;
    }
    public void setMenuId(int menuId)
    {
        this.menuId = menuId;
    }
    public void setDiscount(int discount)
    {
        this.discount = discount;
    }
    public void setUsed(boolean used)
    {
        this.used = used;
    }
    public void setCreatedAt(String createdAt)
    {
        this.createdAt = createdAt;
    }
    public boolean isUsed() {
        return used;
    }



    @Override
    public String toString() {
        return "CouponDTO{" +
                "couponId=" + couponId +
                ", userId='" + userId + '\'' +
                ", menuId=" + menuId +
                ", discount=" + discount +
                ", used=" + used +
                ", createdAt='" + createdAt + '\'' +
                '}';
    }
}
