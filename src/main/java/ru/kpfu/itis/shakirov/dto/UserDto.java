package ru.kpfu.itis.shakirov.dto;

public class UserDto {

    private int id;
    private String name;
    private String login;
    private String lastname;
    private String photoPath;
    private Integer role;

    public UserDto(Integer id, String name, String login, String lastname, String photoPath, Integer role) {
        this.id = id;
        this.name = name;
        this.login = login;
        this.lastname = lastname;
        this.photoPath = photoPath;
        this.role = role;
    }

    public Integer getId() {
        return id;
    }
    public String getName() {
        return name;
    }

    public String getLogin() {
        return login;
    }

    public String getLastname() {
        return lastname;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public Integer getRole() {
        return role;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public void setRole(Integer role) {
        this.role = role;
    }
}
