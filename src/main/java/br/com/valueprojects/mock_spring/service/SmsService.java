package br.com.valueprojects.mock_spring.service;

import br.com.valueprojects.mock_spring.model.Sms;

// Serviço simples para envio de SMS
public class SmsService {

    public void enviarSms(Sms sms) {
        // Simulação de envio
        System.out.println("📲 Enviando SMS: " + sms.getMensagem() + " para " + sms.getDestinatario());
        sms.setEnviado(true); // marca como enviado
    }
}
