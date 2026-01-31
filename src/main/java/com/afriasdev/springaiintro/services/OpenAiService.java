package com.afriasdev.springaiintro.services;

import com.afriasdev.springaiintro.model.Answer;
import com.afriasdev.springaiintro.model.GetCapitalRequest;
import com.afriasdev.springaiintro.model.Question;

public interface OpenAiService {

    String getAnswer(String question);

    Answer getAnswer(Question question);

    Answer getCapital(GetCapitalRequest getCapitalRequest);
}
