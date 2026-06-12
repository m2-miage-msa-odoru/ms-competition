package fello.miage.mappers;

import fello.miage.modeles.CompetitionEntity;
import fello.miage.modeles.ResultatEntity;
import fello.miage.requests.CompetitionRequest;
import fello.miage.requests.ResultatRequest;
import org.mapstruct.Mapper;
import fello.miage.responses.CompetitionDTO;
import fello.miage.responses.ResultatDTO;

import java.util.List;


@Mapper(componentModel = "spring")
public interface CompetitionMapper {

    CompetitionDTO toDTO(CompetitionEntity competitionEntity);

    CompetitionEntity toEntity(CompetitionRequest competitionRequest);

    List<CompetitionDTO> toCompetitionDTOs(List<CompetitionEntity> competitionEntities);

    ResultatEntity toEntity(ResultatRequest resultatRequest);

    ResultatDTO toDTO(ResultatEntity resultatEntity);
}
