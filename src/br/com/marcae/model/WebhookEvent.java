package br.com.marcae.model;


import br.com.marcae.model.enums.StatusProcessamento;

import java.time.LocalDateTime;

public class WebhookEvent {

    private Long id;
    private String eventIdExterno;
    private String payloadBruto;
    private StatusProcessamento statusEvento;
    private LocalDateTime recebidoEm;

    public WebhookEvent(String eventIdExterno, String payloadBruto) {
        validarEventIdExterno(eventIdExterno);
        validarPayloadBruto(payloadBruto);
        this.eventIdExterno = eventIdExterno.trim();
        this.payloadBruto = payloadBruto;
        this.statusEvento = StatusProcessamento.RECEBIDO;
        this.recebidoEm = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getEventIdExterno() {
        return eventIdExterno;
    }

    public String getPayloadBruto() {
        return payloadBruto;
    }

    public StatusProcessamento getStatusEvento() {
        return statusEvento;
    }

    public LocalDateTime getRecebidoEm() {
        return recebidoEm;
    }

    private static void validarEventIdExterno(String eventIdExterno) {
        if (eventIdExterno == null || eventIdExterno.isBlank()) {
            throw new IllegalArgumentException("O eventIdExterno não pode ser vazio.");
        }
    }

    private static void validarPayloadBruto(String payloadBruto) {
        if (payloadBruto == null || payloadBruto.isBlank()) {
            throw new IllegalArgumentException("O payload não pode ser vazio.");
        }
    }

    public void marcarComoProcessado() {
        if (this.statusEvento == StatusProcessamento.PROCESSADO) {
            throw new IllegalStateException("O evento já está como processado.");
        }
        this.statusEvento = StatusProcessamento.PROCESSADO;
    }

    public void marcarComoErro() {
        if (this.statusEvento == StatusProcessamento.PROCESSADO) {
            throw new IllegalStateException("Um evento marcado como processado não pode ser marcado como erro.");
        }
        this.statusEvento = StatusProcessamento.ERRO;
    }
}