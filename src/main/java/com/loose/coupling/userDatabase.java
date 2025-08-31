package com.loose.coupling;

public class userDatabase implements UserDataProvider{
    @Override
    public String getUserDetails() {
        return "User Deatils from database";
    }
}
