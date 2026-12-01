package com.smart_parking.smart_parking.service;

import com.smart_parking.smart_parking.dto.ReservationRequest;
import com.smart_parking.smart_parking.dto.ReservationResponse;
import com.smart_parking.smart_parking.dto.ReservationUpdateRequest;
import com.smart_parking.smart_parking.entity.ParkingSlot;
import com.smart_parking.smart_parking.entity.Reservation;
import com.smart_parking.smart_parking.entity.User;
import com.smart_parking.smart_parking.entity.Vehicle;
import com.smart_parking.smart_parking.enums.ReservationStatus;
import com.smart_parking.smart_parking.repository.ParkingSlotRepository;
import com.smart_parking.smart_parking.repository.ReservationRepository;
import com.smart_parking.smart_parking.repository.UserRepository;
import com.smart_parking.smart_parking.repository.VehicleRepository;
import com.smart_parking.smart_parking.validator.ReservationValidate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.security.access.AccessDeniedException;

import javax.xml.validation.Validator;
import java.time.LocalDateTime;
import java.util.List;

import static com.smart_parking.smart_parking.enums.ReservationStatus.RESERVED;


@Service
public class ReservationServiceImpl implements ReservationService{
    private final ReservationRepository reservationRepository;
    private final ParkingSlotRepository parkingSlotRepository;
    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;
    public ReservationServiceImpl(ReservationRepository reservationRepository,ParkingSlotRepository parkingSlotRepository,UserRepository userRepository,VehicleRepository vehicleRepository)
    {
        this.reservationRepository=reservationRepository;
        this.parkingSlotRepository=parkingSlotRepository;
        this.userRepository = userRepository;
        this.vehicleRepository=vehicleRepository;
    }
    public ReservationResponse doReservation(ReservationRequest reservationRequest) {
        ReservationValidate.reservationValidate(reservationRequest);
        ParkingSlot parkingSlot = parkingSlotRepository.findById(reservationRequest.getParkingSlotId()).orElseThrow(()->new IllegalArgumentException("Parking slot not found"));
        boolean isReserved = reservationRepository.existsByParkingSlotIdAndStartTimeLessThanAndEndTimeGreaterThanAndStatus(parkingSlot.getId(), reservationRequest.getEndTime(),reservationRequest.getStartTime(),RESERVED);
        if(isReserved)
        {
            throw new IllegalArgumentException("Parking slot is already reserved for this time");
        }
        User user =  userRepository.findById(reservationRequest.getUserId()).orElseThrow(()->new IllegalArgumentException("User not found"));
        Vehicle vehicle = vehicleRepository.findById(reservationRequest.getVehicleId()).orElseThrow(()->new IllegalArgumentException("Vehicle not found"));
        if(!vehicle.getUser().getId().equals(user.getId()))
        {
            throw new IllegalArgumentException("Vehicle does not belong to this user");
        }
        Reservation reservation=new Reservation();
        reservation.setUser(user);
        reservation.setVehicle(vehicle);
        reservation.setParkingSlot(parkingSlot);
        reservation.setStartTime(reservationRequest.getStartTime());
        reservation.setEndTime(reservationRequest.getEndTime());
        reservation.setStatus(RESERVED);
        Reservation newReservation = reservationRepository.save(reservation);
        return new ReservationResponse(true,"Reservation Created Successfully",newReservation);
    }

    @Override
    public List<ReservationResponse> retrieveReservations()
    {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(()->new IllegalArgumentException("User not found"));
        List<Reservation> reservations = reservationRepository.findByUserId(user.getId());
        return reservations.stream().map(reservation -> new ReservationResponse(true,"Reservations fetched Successfully",reservation)).toList();
    }

    @Override
    public List<ReservationResponse> retrieveAllReservations()
    {
      List<Reservation> reservations = reservationRepository.findAll();
      return reservations.stream().map((reservation -> new ReservationResponse(true,"Fetched all reservations successfully",reservation))).toList();
    }

    @Override
    public ReservationResponse retrieveReservationById(Long reservationId)
    {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userRepository.findByEmail(email).orElseThrow(()->new IllegalArgumentException("User not found"));

        Reservation reservation = reservationRepository.findById(reservationId).orElseThrow(()-> new IllegalArgumentException("Reservation not found"));

        if(!reservation.getUser().getId().equals(user.getId()))
        {
         throw new AccessDeniedException("You can not access this reservation");
        }
       return new ReservationResponse(true,"Reservation get Successfully",reservation);
    }

    @Override
    public ReservationResponse reservationCancel(Long reservationId)
    {
     String email = SecurityContextHolder.getContext().getAuthentication().getName();
     User user = userRepository.findByEmail(email).orElseThrow(()->new IllegalArgumentException("User not found"));
     Reservation reservation = reservationRepository.findById(reservationId).orElseThrow(()->new IllegalArgumentException("Reservation not found"));
     if(!reservation.getUser().getId().equals(user.getId()))
     {
       throw new AccessDeniedException("You can not cancel this reservation");
     }
     if(reservation.getStatus()!= ReservationStatus.RESERVED)
     {
         throw new IllegalArgumentException("Only reserved booking can be cancelled");
     }
     reservation.setStatus(ReservationStatus.CANCELLED);
     Reservation updatedReservation = reservationRepository.save(reservation);
     return new ReservationResponse(true,"Reservation Cancelled Successfully",updatedReservation);
    }

    @Override
    public ReservationResponse reservationUpdate(
            ReservationUpdateRequest reservationUpdateRequest,
            Long reservationId) {

        ReservationValidate.updateReservationValidate(reservationUpdateRequest);

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Reservation not found"));

        if (!reservation.getUser().getId().equals(user.getId())) {
            throw new AccessDeniedException("You cannot update this reservation");
        }

        if (reservation.getStatus() != ReservationStatus.RESERVED) {
            throw new IllegalArgumentException("Only reserved bookings can be updated");
        }

        Vehicle vehicle = vehicleRepository.findById(reservationUpdateRequest.getVehicleId())
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));

        if (!vehicle.getUser().getId().equals(user.getId())) {
            throw new AccessDeniedException("Vehicle does not belong to this user");
        }

        ParkingSlot parkingSlot = parkingSlotRepository
                .findById(reservationUpdateRequest.getParkingSlotId())
                .orElseThrow(() -> new IllegalArgumentException("Parking slot not found"));

        boolean isReserved = reservationRepository
                .existsByParkingSlotIdAndIdNotAndStartTimeLessThanAndEndTimeGreaterThanAndStatus(
                        parkingSlot.getId(),
                        reservation.getId(),
                        reservationUpdateRequest.getEndTime(),
                        reservationUpdateRequest.getStartTime(),
                        ReservationStatus.RESERVED
                );

        if (isReserved) {
            throw new IllegalArgumentException(
                    "Parking slot is already reserved for this time"
            );
        }

        reservation.setVehicle(vehicle);
        reservation.setParkingSlot(parkingSlot);
        reservation.setStartTime(reservationUpdateRequest.getStartTime());
        reservation.setEndTime(reservationUpdateRequest.getEndTime());

        Reservation updatedReservation = reservationRepository.save(reservation);

        return new ReservationResponse(
                true,
                "Reservation updated successfully",
                updatedReservation
        );
    }

    @Override
    public List<ReservationResponse> retrieveReservationHistory()
    {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElseThrow(()-> new IllegalArgumentException("User not found"));
       List<Reservation> reservations =  reservationRepository.findByUserIdAndStatusIn(user.getId(),List.of(ReservationStatus.CANCELLED,ReservationStatus.COMPLETED) );
        return reservations.stream()
                .map((newRes)-> new ReservationResponse(true,"Reservation got successfully",newRes)).toList();
    }

}
