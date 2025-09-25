package vn.iotstar.service;

import vn.iotstar.model.User_23110276;

public interface IUserService_23110276 {
    User_23110276 findByEmail(String email);
    void insert(User_23110276 u);
}
