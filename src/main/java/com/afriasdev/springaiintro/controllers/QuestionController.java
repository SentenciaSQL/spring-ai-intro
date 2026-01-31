package com.afriasdev.springaiintro.controllers;

import com.afriasdev.springaiintro.model.Answer;
import com.afriasdev.springaiintro.model.GetCapitalRequest;
import com.afriasdev.springaiintro.model.Question;
import com.afriasdev.springaiintro.services.OpenAiService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QuestionController {

    private final OpenAiService openAiService;

    public QuestionController(OpenAiService openAiService) {
        this.openAiService = openAiService;
    }

    @PostMapping("/ask")
    public Answer askQuestion(@RequestBody Question question) {
        return openAiService.getAnswer(question);
    }

    @PostMapping("/capital")
    public Answer getCapital(@RequestBody GetCapitalRequest stateOrCountry) {
        return openAiService.getCapital(stateOrCountry);
    }
}
