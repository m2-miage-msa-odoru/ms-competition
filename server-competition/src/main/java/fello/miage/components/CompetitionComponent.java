package fello.miage.components;


import fello.miage.exceptions.technical.CompetitionNotFoundException;
import fello.miage.modeles.CompetitionEntity;
import fello.miage.modeles.ResultatEntity;
import fello.miage.repositories.CompetitionRepository;
import fello.miage.repositories.ResultatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


import java.util.List;


@Component
@RequiredArgsConstructor
public class CompetitionComponent {
    private final CompetitionRepository competitionRepository;
    private final ResultatRepository resultatRepository;

    public List<CompetitionEntity> createCompetition(List<CompetitionEntity> competitionEntities) {
        return competitionRepository.saveAll(competitionEntities);
    }

    public List<CompetitionEntity> findByEnseignantEmail(String email) {
        return competitionRepository.findByEnseignantEmail(email);
    }

    public List<CompetitionEntity> findByNiveauCible(String niveau) {
        return competitionRepository.findByNiveauCible(niveau);
    }

    public CompetitionEntity findById(String id) {
        return competitionRepository.findById(id)
                .orElseThrow(() -> new CompetitionNotFoundException("Compétition introuvable : " + id));
    }

    public ResultatEntity saveResultat(ResultatEntity resultat) {
        return resultatRepository.save(resultat);
    }

    public List<ResultatEntity> findResultatsByAdherent(String email) {
        return resultatRepository.findByAdherentEmail(email);
    }
}
