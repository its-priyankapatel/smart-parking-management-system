package com.smart_parking.smart_parking.service;

import com.smart_parking.smart_parking.dto.ReservationRequest;
import com.smart_parking.smart_parking.dto.ReservationResponse;
import com.smart_parking.smart_parking.dto.ReservationUpdateRequest;

import java.util.List;

public interface ReservationService {
    ReservationResponse doReservation(ReservationRequest reservationRequest);
    List<ReservationResponse> retrieveReservations();
    List<ReservationResponse> retrieveAllReservations();
    ReservationResponse retrieveReservationById(Long reservationId);
    ReservationResponse reservationCancel(Long reservationId);
    ReservationResponse reservationUpdate(ReservationUpdateRequest reservationUpdateRequest,Long reservationId);
    List<ReservationResponse> retrieveReservationHistory();
}
