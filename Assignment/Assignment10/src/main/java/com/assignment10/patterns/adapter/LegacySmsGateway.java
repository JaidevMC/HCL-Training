package com.assignment10.patterns.adapter;

public class LegacySmsGateway {

    public void sendSms(String message) {
        System.out.println("Legacy SMS Gateway: " + message);
    }
}