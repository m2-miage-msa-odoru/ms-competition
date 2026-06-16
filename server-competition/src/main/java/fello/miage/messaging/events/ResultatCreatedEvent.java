package fello.miage.messaging.events;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResultatCreatedEvent {
    private String id_resultat;
    private String id_competition;
    private String adherent_email;
    private Integer note;
}
