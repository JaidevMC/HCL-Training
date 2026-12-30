package com.assignment10.srp;

public class MemberRepository {

    public void save(String name, String email) {

        System.out.println("Saving member to database: " + name);
        System.out.println("Member email: " + email);
    }
}