package vn.iotstar.service.impl;

import vn.iotstar.dao.IUserDao_23110276;
import vn.iotstar.dao.impl.UserDaoImpl_23110276;
import vn.iotstar.model.User_23110276;
import vn.iotstar.service.IUserService_23110276;

public class UserServiceImpl_23110276 implements IUserService_23110276 {
    private IUserDao_23110276 userDao = new UserDaoImpl_23110276();

    @Override
    public User_23110276 findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    @Override
    public void insert(User_23110276 u) {
        userDao.insert(u);
    }
}
