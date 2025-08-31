package com.tight.coupling;

public class userManager {
    // if we change the our data base then we need to change all the database instance.
    private userDatabase userdata =new userDatabase();

    public String getuserinfo(){
        return userdata.getuserdetails();
    }
}
