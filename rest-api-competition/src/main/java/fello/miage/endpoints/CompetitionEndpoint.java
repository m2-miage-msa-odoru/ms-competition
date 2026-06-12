package fello.miage.endpoints;

import fello.miage.responses.CompetitionDTO;
import fello.miage.responses.ResultatDTO;
import fello.miage.responses.ResultatDetailDTO;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import fello.miage.requests.CompetitionRequest;
import fello.miage.requests.ResultatRequest;

import java.util.List;

@RestController
@RequestMapping("api/v1/competitions")
public interface CompetitionEndpoint {


    @ApiResponse(responseCode = "201", description = "Création réussie")
    @ResponseStatus(code = HttpStatus.CREATED)
    @PostMapping("/create")
    List<CompetitionDTO> creatCompetitions(@RequestBody List<CompetitionRequest> competitions);

    @ApiResponse(responseCode = "200", description = "Liste des compétitions de l'enseignant")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/by-enseignant/{email}")
    List<CompetitionDTO> getCompetitionsByEnseignantEmail(@PathVariable("email") String email);

    @ApiResponse(responseCode = "200", description = "Liste des compétitions pour un niveau donné")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/by-niveau/{niveau}")
    List<CompetitionDTO> getCompetitionsByNiveau(@PathVariable("niveau") String niveau);

    @ApiResponse(responseCode = "200", description = "Compétition trouvée")
    @ApiResponse(responseCode = "404", description = "Compétition introuvable")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/{id}")
    CompetitionDTO getCompetitionById(@PathVariable("id") String id);

    @ApiResponse(responseCode = "201", description = "Résultat (note) enregistré")
    @ResponseStatus(code = HttpStatus.CREATED)
    @PostMapping("/resultats")
    ResultatDTO enregistrerResultat(@RequestBody ResultatRequest resultat);

    @ApiResponse(responseCode = "200", description = "Liste des compétitions notées de l'adhérent (avec la note)")
    @ResponseStatus(code = HttpStatus.OK)
    @GetMapping("/resultats/by-adherent/{email}")
    List<ResultatDetailDTO> getResultatsByAdherent(@PathVariable("email") String email);
}
