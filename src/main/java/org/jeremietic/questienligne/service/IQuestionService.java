package org.jeremietic.questienligne.service;

import org.jeremietic.questienligne.model.Question;
import org.springframework.data.crossstore.ChangeSetPersister;

import java.util.List;
import java.util.Optional;

public interface IQuestionService {

    Question createQuestion(Question question);


    List<Question> getAllQuestions();


    Optional<Question> getQuestionById(Long id);


    List<String> getAllSujets();

    Question updateQuestion(Long id, Question question) throws ChangeSetPersister.NotFoundException;


    void deleteQuestion(Long id);

    List<Question> getQuestionsForUser(Integer numOfQuestion, String sujet);

}
