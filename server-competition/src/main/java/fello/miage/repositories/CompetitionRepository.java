package fello.miage.repositories;

import fello.miage.modeles.CompetitionEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CompetitionRepository extends MongoRepository<CompetitionEntity, String> {

    // @Query évite l'ambiguïté de Spring Data sur le '_' dans le nom du champ
    // (qui sinon serait interprété comme navigation imbriquée enseignant.email)
    @Query("{ 'enseignant_email' : ?0 }")
    List<CompetitionEntity> findByEnseignantEmail(String email);

    @Query("{ 'niveau_cible' : ?0 }")
    List<CompetitionEntity> findByNiveauCible(String niveau);
}
