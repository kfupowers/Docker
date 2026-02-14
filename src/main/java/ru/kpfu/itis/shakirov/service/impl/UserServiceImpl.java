package ru.kpfu.itis.shakirov.service.impl;

import ru.kpfu.itis.shakirov.dao.UserDao;
import ru.kpfu.itis.shakirov.dao.impl.UserDaoImpl;
import ru.kpfu.itis.shakirov.dto.UserDto;
import ru.kpfu.itis.shakirov.entity.User;
import ru.kpfu.itis.shakirov.service.UserService;
import ru.kpfu.itis.shakirov.util.PasswordUtil;

import java.sql.SQLException;
import java.util.List;

public class UserServiceImpl implements UserService {

    private final UserDao userDao = new UserDaoImpl();

    @Override
    public List<UserDto> getAll() {
        return userDao.getAll().stream().map(
                u -> new UserDto(u.getId(), u.getName(), u.getLogin(), u.getLastname(), u.getPhotoPath(), u.getRole())
        ).toList();
    }

    @Override
    public UserDto getById(int id) {
        User u = userDao.getById(id);
        if(u == null) return null;
        else return new UserDto(u.getId(), u.getName(), u.getLogin(), u.getLastname(), u.getPhotoPath(), u.getRole());
    }

    @Override
    public boolean signUp(String login, String password, String name, String lastname, String photoPath, Integer role) {
        try {
            return userDao.save(new User(login, PasswordUtil.encrypt(password), name, lastname, photoPath, role));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean getByLoginAndPassword(String login, String password){
        return userDao.getByLoginAndPassword(login, PasswordUtil.encrypt(password));
    }

    @Override
    public UserDto getByLogin(String login) {
        User u = userDao.getByLogin(login);
        if(u == null) return null;
        else return new UserDto(u.getId(), u.getName(), u.getLogin(), u.getLastname(), u.getPhotoPath(), u.getRole());
    }

}
