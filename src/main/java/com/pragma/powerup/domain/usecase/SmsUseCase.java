package com.pragma.powerup.domain.usecase;

import com.pragma.powerup.domain.api.ISmsServicesPort;
import com.pragma.powerup.domain.spi.ISmsGatewayPort;

public class SmsUseCase implements ISmsServicesPort {

    private final ISmsGatewayPort smsGatewayPort;

    public SmsUseCase(ISmsGatewayPort smsGatewayPort) {
        this.smsGatewayPort = smsGatewayPort;
    }

    @Override
    public void sendSMS(String phoneNumber, String message) {
        smsGatewayPort.sendSMS(phoneNumber, message);
    }
}
