package org.jeremietic.questienligne.repository;

import org.jeremietic.questienligne.model.Question;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    @Query("SELECT DISTINCT q.subject FROM Question q")

    List<String> findDistinctSujet();

    Page<Question> findBySujet(String sujet, Pageable pageable);


}
