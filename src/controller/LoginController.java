package controller;

import dao.UserDao;
import model.User;

public class LoginController {

    private UserDao userDao;

    public LoginController() {

        userDao = new UserDao();
    }

    public User login(String username,
                      String password) {

        return userDao.validateUser(
                username,
                password
        );
    }
}