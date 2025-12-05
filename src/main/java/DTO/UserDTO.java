package dto;

public class UserDTO {

    //변수
    private String userId;
    private String password;
    private String name;
    private String role;
    private String createdAt;

    public UserDTO() {}

    //기본 생성자
    public UserDTO(String userId, String password, String name, String role, String createdAt)
    {
        this.userId = userId;
        this.password = password;
        this.name = name;
        this.role = role;
        this.createdAt = createdAt;
    }

    //getter
    public String getUserId()
    {
        return userId;
    }
    public String getPassword()
    {
        return password;
    }
    public String getName()
    {
        return name;
    }
    public String getRole()
    {
        return role;
    }
    public String getCreatedAt()
    {
        return createdAt;
    }

    //setter
    public void setUserId(String userId)
    {
        this.userId = userId;
    }
    public void setPassword(String password)
    {
        this.password = password;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setRole(String role)
    {
        this.role = role;
    }
    public void setCreatedAt(String createdAt)
    {
        this.createdAt = createdAt;
    }
}
