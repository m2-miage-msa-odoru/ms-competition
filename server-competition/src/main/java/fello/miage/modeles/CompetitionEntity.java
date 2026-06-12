package fello.miage.modeles;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Document(collection = "competitions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompetitionEntity {

    @Id
    private String id_competition;

    @NotBlank
    private String titre;

    @NotBlank
    private String niveau_cible;

    private LocalDateTime debut;

    @NotNull
    private Integer duree;

    private String lieu;

    private String enseignant_email;
}
