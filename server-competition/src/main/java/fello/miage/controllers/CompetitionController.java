package fello.miage.controllers;

import fello.miage.endpoints.CompetitionEndpoint;
import fello.miage.requests.CompetitionRequest;
import fello.miage.requests.ResultatRequest;
import fello.miage.responses.CompetitionDTO;
import fello.miage.responses.ResultatDTO;
import fello.miage.responses.ResultatDetailDTO;
import fello.miage.services.CompetitionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CompetitionController implements CompetitionEndpoint {
    private final CompetitionService competitionService;

    @Override
    public List<CompetitionDTO> creatCompetitions(List<CompetitionRequest> competitions) {
        return competitionService.creatCompetitions(competitions);
    }

    @Override
    public List<CompetitionDTO> getCompetitionsByEnseignantEmail(String email) {
        return competitionService.getCompetitionsByEnseignantEmail(email);
    }

    @Override
    public List<CompetitionDTO> getCompetitionsByNiveau(String niveau) {
        return competitionService.getCompetitionsByNiveau(niveau);
    }

    @Override
    public CompetitionDTO getCompetitionById(String id) {
        return competitionService.getCompetitionById(id);
    }

    @Override
    public ResultatDTO enregistrerResultat(ResultatRequest resultat) {
        return competitionService.enregistrerResultat(resultat);
    }

    @Override
    public List<ResultatDetailDTO> getResultatsByAdherent(String email) {
        return competitionService.getResultatsByAdherent(email);
    }
}
