package lk.uom.hotel_management_system_be.repository;

import lk.uom.hotel_management_system_be.entity.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<ReservationEntity,Long> {
    @Query("SELECT CASE WHEN COUNT(r) > 0 THEN false ELSE true END " +
            "FROM ReservationEntity r " +
            "WHERE r.event.id = :eventId " +
            "AND r.status = 'ACTIVE' " +
            "AND NOT (r.checkOutDate <= :checkIn OR r.checkInDate >= :checkOut)")
    Boolean checkAvailability(@Param("eventId") Long eventId,
                              @Param("checkIn") LocalDate checkIn,
                              @Param("checkOut") LocalDate checkOut);



    @Query("SELECT r FROM ReservationEntity r WHERE r.user.id = :userId")
    List<ReservationEntity> findAllByUserId(Long userId);
}
