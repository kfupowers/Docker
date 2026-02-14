package ru.kpfu.itis.shakirov.entity;

public class User {

    private Integer id;
    private String login;
    private String password;
    private String name;
    private String lastname;
    private String photoPath;
    private Integer role;

    public User() {}

    public User(String login, String password, String name, String lastname, String photoPath, Integer role) {
        this.login = login;
        this.password = password;
        this.name = name;
        this.lastname = lastname;
        this.photoPath = photoPath;
        this.role = role;
    }

    public User(Integer id, String login, String password, String name, String lastname, String photoPath, Integer role) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.name = name;
        this.lastname = lastname;
        this.photoPath = photoPath;
        this.role = role;
    }

    public Integer getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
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
}

