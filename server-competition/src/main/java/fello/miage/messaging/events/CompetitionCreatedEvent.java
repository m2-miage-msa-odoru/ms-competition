package fello.miage.messaging.events;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompetitionCreatedEvent {
    private String id_competition;
    private String titre;
    private String niveau_cible;
    private LocalDateTime debut;
}
