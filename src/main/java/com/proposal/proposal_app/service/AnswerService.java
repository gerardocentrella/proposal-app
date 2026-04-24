package com.proposal.proposal_app.service;

import com.proposal.proposal_app.model.Answer;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.FilterWriter;
import java.io.IOException;

@Service
public class AnswerService {

    public void saveAnswer(Answer answer){
        System.out.println("RISPOSTA: " + answer.getRisposta());

        try (FileWriter writer = new FileWriter("risposte.txt", true))
        {
            writer.write(answer.getRisposta() + " - " + answer.getTimestamp() + "\n");
        }catch (IOException e)
        {
            e.printStackTrace();
        }
    }

}
