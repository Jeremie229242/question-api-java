package org.jeremietic.questienligne.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@Entity
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @NotBlank
    private String question;

    @NotBlank
    private String sujet;


    @NotBlank
    private String questionType;

    @NotBlank
    @ElementCollection
    private List<String> choix;

    @NotBlank
    @ElementCollection
    private List<String> reponsescorrect;


}
