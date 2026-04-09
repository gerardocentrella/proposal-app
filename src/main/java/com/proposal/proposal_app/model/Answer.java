package com.proposal.proposal_app.model;

import java.time.LocalDateTime;

public class Answer {

    private String risposta;
    private LocalDateTime timestamp;

    public Answer() {}

    public Answer(String risposta){
        this.risposta = risposta;
        this.timestamp = LocalDateTime.now();
    }

    public String getRisposta() {
        return risposta;
    }

    public void setRisposta(String risposta) {
        this.risposta = risposta;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

}
