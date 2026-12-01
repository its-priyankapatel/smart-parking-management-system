package com.smart_parking.smart_parking.repository;

import com.smart_parking.smart_parking.dto.ReservationResponse;
import com.smart_parking.smart_parking.entity.ParkingSlot;
import com.smart_parking.smart_parking.entity.Reservation;
import com.smart_parking.smart_parking.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Long> {
       boolean existsByParkingSlotIdAndStartTimeLessThanAndEndTimeGreaterThanAndStatus(Long parkingSlotId, LocalDateTime requestedEnd, LocalDateTime requestedStart, ReservationStatus status);
       List<Reservation> findByUserId(Long userId);
       boolean existsByParkingSlotIdAndIdNotAndStartTimeLessThanAndEndTimeGreaterThanAndStatus(
            Long parkingSlotId,
            Long reservationId,
            LocalDateTime requestedEnd,
            LocalDateTime requestedStart,
            ReservationStatus status
       );
       List<Reservation>findByUserIdAndStatusIn(Long userId, Collection<ReservationStatus>statuses);

}
