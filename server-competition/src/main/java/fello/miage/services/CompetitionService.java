package fello.miage.services;

import fello.miage.components.CompetitionComponent;
import fello.miage.exceptions.rest.BadRequestRestException;
import fello.miage.mappers.CompetitionMapper;
import fello.miage.messaging.producer.RabbitMQProducer;
import fello.miage.modeles.CompetitionEntity;
import fello.miage.modeles.ResultatEntity;
import fello.miage.requests.CompetitionRequest;
import fello.miage.requests.ResultatRequest;
import fello.miage.responses.CompetitionDTO;
import fello.miage.responses.ResultatDTO;
import fello.miage.responses.ResultatDetailDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@AllArgsConstructor
@Service
public class CompetitionService {
    private final CompetitionMapper competitionMapper;
    private final CompetitionComponent competitionComponent;
    private final RabbitMQProducer rabbitMQProducer;

    public List<CompetitionDTO> creatCompetitions(List<CompetitionRequest> competitionRequests) {
        try {
            List<CompetitionEntity> entities = competitionRequests.stream()
                    .map(competitionMapper::toEntity)
                    .collect(Collectors.toList());

            List<CompetitionEntity> saved = competitionComponent.createCompetition(entities);

            // Publie un événement par compétition créée (alimente ms-stats)
            saved.forEach(rabbitMQProducer::publishCompetitionCreated);

            return saved.stream()
                    .map(competitionMapper::toDTO)
                    .collect(Collectors.toList());

        } catch (Exception e) {
            throw new BadRequestRestException(e.getMessage());
        }
    }

    public List<CompetitionDTO> getCompetitionsByEnseignantEmail(String email) {
        try {
            return competitionComponent.findByEnseignantEmail(email).stream()
                    .map(competitionMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new BadRequestRestException(e.getMessage());
        }
    }

    public List<CompetitionDTO> getCompetitionsByNiveau(String niveau) {
        try {
            return competitionComponent.findByNiveauCible(niveau).stream()
                    .map(competitionMapper::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new BadRequestRestException(e.getMessage());
        }
    }

    public CompetitionDTO getCompetitionById(String id) {
        return competitionMapper.toDTO(competitionComponent.findById(id));
    }

    public ResultatDTO enregistrerResultat(ResultatRequest resultatRequest) {
        // Garantit que la compétition existe avant d'enregistrer la note (404 sinon).
        competitionComponent.findById(resultatRequest.getId_competition());

        ResultatEntity toSave = competitionMapper.toEntity(resultatRequest);
        ResultatEntity saved = competitionComponent.saveResultat(toSave);

        // Publie un événement résultat créé (alimente ms-stats)
        rabbitMQProducer.publishResultatCreated(saved);

        return competitionMapper.toDTO(saved);
    }

    public List<ResultatDetailDTO> getResultatsByAdherent(String email) {
        return competitionComponent.findResultatsByAdherent(email).stream()
                .map(resultat -> ResultatDetailDTO.builder()
                        .id_resultat(resultat.getId_resultat())
                        .note(resultat.getNote())
                        .competition(competitionMapper.toDTO(
                                competitionComponent.findById(resultat.getId_competition())))
                        .build())
                .collect(Collectors.toList());
    }
}
