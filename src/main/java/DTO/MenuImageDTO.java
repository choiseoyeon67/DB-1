package dto;

public class MenuImageDTO {

    private int imgId;
    private int menuId;
    private byte[] imageData;

    public MenuImageDTO() {}

    //생성자
    public MenuImageDTO(int imgId, int menuId, byte[] imageData)
    {
        this.imgId = imgId;
        this.menuId = menuId;
        this.imageData = imageData;
    }

    //getter
    public int getImgId()
    {
        return imgId;
    }
    public int getMenuId()
    {
        return menuId;
    }
    public byte[] getImageData()
    {
        return imageData;
    }

    //setter
    public void setImgId(int imgId)
    {
        this.imgId = imgId;
    }
    public void setMenuId(int menuId)
    {
        this.menuId = menuId;
    }
    public void setImageData(byte[] imageData)
    {
        this.imageData = imageData;
    }

    @Override
    public String toString()
    {
        return "MenuImageDTO{" +
                "imgId=" + imgId +
                ", menuId=" + menuId +
                ", imageData(length)=" + (imageData != null ? imageData.length : 0) +
                '}';
    }
}
