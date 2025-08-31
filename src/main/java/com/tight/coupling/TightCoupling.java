package com.tight.coupling;

public class TightCoupling {
    public static void main(String[] args) {
        userManager usermanage = new userManager();
        System.out.println(usermanage.getuserinfo());
    }
}