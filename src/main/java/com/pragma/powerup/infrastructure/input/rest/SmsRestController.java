package com.pragma.powerup.infrastructure.input.rest;

import com.pragma.powerup.application.dto.request.SmsRequestDto;
import com.pragma.powerup.application.handler.ISmsHandler;
import com.pragma.powerup.infrastructure.exceptionhandler.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sms")
@Tag(name = "SMS Controller", description = "Endpoints para el envío de notificaciones de pedidos")
public class SmsRestController {

    private final ISmsHandler smsHandler;


    @Operation(summary = "Envía un mensaje SMS para notificar al cliente",
            description = "Este endpoint es invocado por un Empleado para notificar al cliente que su pedido está 'Listo' o 'Preparandose'. Requiere autorización JWT con el rol ROLE_EMPLEADO.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Mensaje procesado para envío exitosamente."),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos (ej. número de teléfono mal formado).", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "No autorizado (Token JWT faltante o inválido).",  content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Acceso denegado (El usuario no tiene el rol EMPLEADO).", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor.", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "502", description = "Twilio no pudo enviar el mensaje.", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
    })
    @PostMapping("/send")
    public ResponseEntity<Void> sendSms(@RequestBody SmsRequestDto smsRequest) {
        smsHandler.sendSms(smsRequest);
        return ResponseEntity.ok().build();
    }


}
