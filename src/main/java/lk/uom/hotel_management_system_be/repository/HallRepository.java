package lk.uom.hotel_management_system_be.repository;

import lk.uom.hotel_management_system_be.entity.HallEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HallRepository extends JpaRepository<HallEntity,Long> {
}
