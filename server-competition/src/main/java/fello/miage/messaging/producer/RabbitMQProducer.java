package fello.miage.messaging.producer;

import fello.miage.messaging.config.RabbitMQConfig;
import fello.miage.messaging.events.CompetitionCreatedEvent;
import fello.miage.messaging.events.ResultatCreatedEvent;
import fello.miage.modeles.CompetitionEntity;
import fello.miage.modeles.ResultatEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RabbitMQProducer {

    private final RabbitTemplate rabbitTemplate;

    public void publishCompetitionCreated(CompetitionEntity competition) {
        CompetitionCreatedEvent event = CompetitionCreatedEvent.builder()
                .id_competition(competition.getId_competition())
                .titre(competition.getTitre())
                .niveau_cible(competition.getNiveau_cible())
                .debut(competition.getDebut())
                .build();
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.COMPETITION_EXCHANGE,
                RabbitMQConfig.RK_COMPETITION_CREATED,
                event);
    }

    public void publishResultatCreated(ResultatEntity resultat) {
        ResultatCreatedEvent event = ResultatCreatedEvent.builder()
                .id_resultat(resultat.getId_resultat())
                .id_competition(resultat.getId_competition())
                .adherent_email(resultat.getAdherent_email())
                .note(resultat.getNote())
                .build();
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.COMPETITION_EXCHANGE,
                RabbitMQConfig.RK_RESULTAT_CREATED,
                event);
    }
}
