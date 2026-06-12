package fello.miage.requests;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResultatRequest {

    @Schema(description = "Identifiant de la compétition concernée")
    @NotBlank
    private String id_competition;

    @Schema(description = "Email de l'adhérent noté")
    @NotBlank
    @Email
    private String adherent_email;

    @Schema(description = "Note sur 10 (entier de 0 à 10)")
    @NotNull
    @Min(0)
    @Max(10)
    private Integer note;
}
