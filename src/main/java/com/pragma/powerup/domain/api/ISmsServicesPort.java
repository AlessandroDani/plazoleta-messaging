package com.pragma.powerup.domain.api;

public interface ISmsServicesPort {
    void sendSMS(String phoneNumber, String message);

}
