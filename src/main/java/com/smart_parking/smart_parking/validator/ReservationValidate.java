package com.smart_parking.smart_parking.validator;

import com.smart_parking.smart_parking.dto.ReservationRequest;
import com.smart_parking.smart_parking.dto.ReservationUpdateRequest;

public class ReservationValidate {
    public static void reservationValidate(ReservationRequest reservationRequest)
    {
        if(reservationRequest==null)
        {
            throw new IllegalArgumentException("Reservation data is required");
        }
        if(reservationRequest.getUserId()==null)
        {
            throw new IllegalArgumentException("User Id is required");
        }
        if(reservationRequest.getVehicleId()==null)
        {
            throw new IllegalArgumentException("Vehicle Id is required");
        }
        if(reservationRequest.getParkingSlotId()==null)
        {
            throw new IllegalArgumentException("Parking slot id is required");
        }
        if(reservationRequest.getStartTime()==null || reservationRequest.getEndTime()==null)
        {
            throw new IllegalArgumentException("Start time and end time are required");
        }
        if(!reservationRequest.getStartTime().isBefore(reservationRequest.getEndTime()))
        {
            throw new IllegalArgumentException("Starting time must be before ending time");
        }
    }
    public static void updateReservationValidate(ReservationUpdateRequest reservationUpdateRequest)
    {
        if(reservationUpdateRequest==null)
        {
            throw new IllegalArgumentException("Reservation data is required");
        }
        if(reservationUpdateRequest.getVehicleId()==null)
        {
            throw new IllegalArgumentException("Vehicle Id is required");
        }
        if(reservationUpdateRequest.getParkingSlotId()==null)
        {
            throw new IllegalArgumentException("ParkingSlot Id is required");
        }
        if(reservationUpdateRequest.getStartTime()==null || reservationUpdateRequest.getEndTime()==null)
        {
            throw new IllegalArgumentException("Start time and end time are required");
        }
        if(!reservationUpdateRequest.getStartTime().isBefore(reservationUpdateRequest.getEndTime()))
        {
            throw new IllegalArgumentException("Starting time must be before ending Time");
        }
    }
}
