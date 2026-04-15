package csd214.app.repositories;

import csd214.app.entities.MagazineEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MagazineRepository extends JpaRepository<MagazineEntity, Long> {
    // Spring Data JPA provides all CRUD methods automatically
}