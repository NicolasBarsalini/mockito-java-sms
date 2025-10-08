package br.com.valueprojects.mock_spring.model;

// Representa um SMS simples
public class Sms {

    private String destinatario;   // Número ou nome
    private String mensagem;       // Conteúdo do SMS
    private boolean enviado;       // Flag de envio

    public Sms(String destinatario, String mensagem) {
        this.destinatario = destinatario;
        this.mensagem = mensagem;
        this.enviado = false;      // Começa como não enviado
    }

    public String getDestinatario() { return destinatario; }

    public String getMensagem() { return mensagem; }

    public boolean isEnviado() { return enviado; }

    public void setEnviado(boolean enviado) { this.enviado = enviado; }

    @Override
    public String toString() {
        return "[SMS para: " + destinatario + " | msg: '" + mensagem + "' | enviado: " + enviado + "]";
    }
}
