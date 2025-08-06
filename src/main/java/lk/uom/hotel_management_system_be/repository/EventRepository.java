package lk.uom.hotel_management_system_be.repository;

import lk.uom.hotel_management_system_be.entity.EventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<EventEntity, Long> {
    @Query("SELECT e FROM EventEntity e WHERE e.category.id = :categoryId AND e.status = 'ACTIVE'")
    List<EventEntity> findByCategory_Id(@Param("categoryId") Long categoryId);
}
