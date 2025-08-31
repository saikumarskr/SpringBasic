package com.loose.coupling;

public class WebService implements UserDataProvider{
    @Override
    public String getUserDetails() {
        return "Fetching data from Web Service";
    }
}
