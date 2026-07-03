package com.example.mphuongapp;

import java.util.ArrayList;

import models.UserAccount;

public class ListUserAccount {
    public static ArrayList<UserAccount> getUserAccounts() {
        ArrayList<UserAccount>database=new ArrayList<>();

        database.add(new UserAccount("admin","123","admin","Yune",true));
        database.add(new UserAccount("user1","123","employee","Na",true));
        database.add(new UserAccount("user2","123","employee","Mi",true));
        database.add(new UserAccount("user3","123","employee","Lala",true));

        return database;
    }
    public static UserAccount login(String username, String password)
    {
        ArrayList<UserAccount>database=getUserAccounts();
        for(UserAccount user:database)
        {
            if(user.getUsername().equalsIgnoreCase(username) &&
            user.getPassword().equals(password))
            {
                return user;
            }
        }
        return null;
    }
}