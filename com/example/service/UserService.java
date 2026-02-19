package com.example.service;

import org.directwebremoting.annotations.RemoteProxy;
import org.directwebremoting.annotations.RemoteMethod;

import java.util.ArrayList;
import java.util.List;

@RemoteProxy(name = "UserService")
public class UserService {

    @RemoteMethod
    public String getUserName(String userId) {
        return "User_" + userId;
    }

    @RemoteMethod
    public int getUserAge(String userId) {
        return 30;
    }

    @RemoteMethod
    public List<String> getUserRoles(String userId) {
        List<String> roles = new ArrayList<>();
        roles.add("ADMIN");
        roles.add("USER");
        return roles;
    }
}
