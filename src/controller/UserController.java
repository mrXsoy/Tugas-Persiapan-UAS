package controller;

import DAO.UserDAO;
import model.User;

public class UserController {

    private final UserDAO dao;

    public UserController() {
        dao = new UserDAO();
    }

    public User login(String username, String password) {
        return dao.login(username, password);
    }
}