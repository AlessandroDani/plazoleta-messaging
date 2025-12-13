package com.pragma.powerup.application.handler.impl;

import com.pragma.powerup.application.dto.request.SmsRequestDto;
import com.pragma.powerup.application.handler.ISmsHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SmsHandler implements ISmsHandler {


    @Override
    public void sendSms(SmsRequestDto smsRequest) {
        
    }
}
