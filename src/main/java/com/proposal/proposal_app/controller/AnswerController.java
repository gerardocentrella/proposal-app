package com.proposal.proposal_app.controller;

import com.proposal.proposal_app.model.Answer;
import com.proposal.proposal_app.service.AnswerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AnswerController {

    private final AnswerService answerService;


    public AnswerController(AnswerService answerService) {
        this.answerService = answerService;
    }

    @PostMapping("/answer")
    public void receiveAnswer(@RequestBody Answer answer) {
        answerService.saveAnswer(answer);
    }
}
