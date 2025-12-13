package com.pragma.powerup.infrastructure.out.twilio.adapter;

import com.pragma.powerup.domain.spi.ISmsGatewayPort;
import com.pragma.powerup.infrastructure.exception.NotificationFailedException;
import com.pragma.powerup.infrastructure.out.twilio.adapter.configuration.TwilioConfiguration;
import com.twilio.Twilio;
import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TwilioSmsAdapter implements ISmsGatewayPort {

    private final TwilioConfiguration twilioConfiguration;
    @Override
    public void sendSMS(String phoneNumber, String message) {
        try{
            Twilio.init(twilioConfiguration.getAccountSid(), twilioConfiguration.getAuthToken());
            Message msg = Message.creator(
                    new com.twilio.type.PhoneNumber("+573013257024"),
                    "MGc018bb329db8ac49a93dae15b2b60158",
                    message
            ).create();
        }catch(ApiException e){
            throw new NotificationFailedException();

        }
    }
}
