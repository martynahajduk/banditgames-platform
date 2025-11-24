package kdg.be.team13.bandit_games.platform.adapter.out.repositories;


import kdg.be.team13.bandit_games.platform.adapter.out.entities.PlayerJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlayerJpaRepository extends JpaRepository<PlayerJpaEntity, UUID> {
    @Query("SELECT p FROM PlayerJpaEntity p WHERE LOWER(p.username) LIKE LOWER(CONCAT('%', :username, '%'))")
    List<PlayerJpaEntity> findByUsernameLike(@Param("username") String username);

    
    Optional<PlayerJpaEntity> findByExternalId(String externalId);

}
