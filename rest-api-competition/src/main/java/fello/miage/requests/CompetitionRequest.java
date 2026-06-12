package fello.miage.requests;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompetitionRequest {

    @Schema(description = "L'Id de la compétition")
    private String id_competition;

    @Schema(description = "Le titre de la compétition")
    @NotBlank
    private String titre;

    @Schema(description = "Le niveau cible pour cette compétition")
    @NotBlank
    private String niveau_cible;

    @Schema(description = "Date du début de la compétition")
    private LocalDateTime debut;

    @Schema(description = "La durée de la compétition")
    @NotNull
    private Integer duree;

    @Schema(description = "Le lieu où aura lieu la compétition")
    private String lieu;

    @Schema(description = "Email de l'enseignant qui crée la compétition")
    private String enseignant_email;
}
