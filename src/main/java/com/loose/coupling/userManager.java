package com.loose.coupling;
public class userManager {
    // if we change the
    private UserDataProvider userpro;

    public userManager(UserDataProvider userpro) {
        this.userpro = userpro;
    }

    public String getuserdetail(){
        return userpro.getUserDetails();
    }
}
