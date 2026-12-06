package com.pragma.powerup;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// Valores falsos: el test solo verifica que el contexto arranque; Twilio.init no se conecta a Twilio.
@SpringBootTest(properties = {
        "jwt.secret=test-secret",
        "twilio.account-sid=AC-test",
        "twilio.auth-token=test-token",
        "twilio.from-number=MG-test"
})
class PowerUpApplicationTests {

    @Test
    void contextLoads() {
    }

}
