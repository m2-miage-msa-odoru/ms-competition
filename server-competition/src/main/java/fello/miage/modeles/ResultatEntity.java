package fello.miage.modeles;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.*;
import lombok.*;

@Document(collection = "resultats")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResultatEntity {

    @Id
    private String id_resultat;

    @NotBlank
    private String id_competition;

    @NotBlank
    private String adherent_email;

    @NotNull
    @Min(0)
    @Max(10)
    private Integer note;
}
