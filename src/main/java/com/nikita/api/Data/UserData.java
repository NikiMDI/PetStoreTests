package com.nikita.api.Data;


import com.nikita.api.Models.UserModel;

public class UserData {
    public static UserModel baseUser(int id, String username, String firstName, String lastName, String email, String password, String phone, int userStatus){
        UserModel user = new UserModel();
        user.setId(id);
        user.setUsername(username);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);
        user.setUserStatus(userStatus);
        return user;
    }
}
