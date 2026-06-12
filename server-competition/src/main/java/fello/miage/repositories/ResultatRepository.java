package fello.miage.repositories;

import fello.miage.modeles.ResultatEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultatRepository extends MongoRepository<ResultatEntity, String> {

    @Query("{ 'id_competition' : ?0 }")
    List<ResultatEntity> findByCompetitionId(String idCompetition);

    @Query("{ 'id_competition' : ?0, 'adherent_email' : ?1 }")
    List<ResultatEntity> findByCompetitionIdAndAdherentEmail(String idCompetition, String adherentEmail);

    @Query("{ 'adherent_email' : ?0 }")
    List<ResultatEntity> findByAdherentEmail(String adherentEmail);
}
