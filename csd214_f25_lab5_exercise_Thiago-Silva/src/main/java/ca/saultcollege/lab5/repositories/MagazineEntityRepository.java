package ca.saultcollege.lab5.repositories;

import ca.saultcollege.lab5.entities.MagazineEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MagazineEntityRepository extends JpaRepository<MagazineEntity, Long> {

}
