package com.smart_parking.smart_parking.controller;

import com.smart_parking.smart_parking.dto.ReservationRequest;
import com.smart_parking.smart_parking.dto.ReservationResponse;
import com.smart_parking.smart_parking.dto.ReservationUpdateRequest;
import com.smart_parking.smart_parking.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservation")
public class ReservationController {
    private final ReservationService reservationService;
    public ReservationController(ReservationService reservationService)
    {
        this.reservationService=reservationService;
    }

    @PostMapping("/create")
    public ResponseEntity<ReservationResponse> createReservation(@RequestBody ReservationRequest reservationRequest)
    {
        ReservationResponse response = reservationService.doReservation(reservationRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/get/my-reservation")
    public ResponseEntity<List<ReservationResponse>> getReservations()
    {
       List<ReservationResponse> responses = reservationService.retrieveReservations();
       return ResponseEntity.status(HttpStatus.OK).body(responses);
    }

    @GetMapping("/get/public")
    public ResponseEntity<List<ReservationResponse>> getAllReservation()
    {
        List<ReservationResponse> responses = reservationService.retrieveAllReservations();
        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }

    @GetMapping("/{id}/get")
    public ResponseEntity<ReservationResponse> getReservationById(@PathVariable Long id)
    {
        ReservationResponse response = reservationService.retrieveReservationById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<ReservationResponse> cancleReservation(@PathVariable Long id)
    {
        ReservationResponse response = reservationService.reservationCancel(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/{id}/update")
    public ResponseEntity<ReservationResponse> updateReservation(@RequestBody ReservationUpdateRequest reservationUpdateRequest, @PathVariable Long id)
    {
        ReservationResponse response = reservationService.reservationUpdate(reservationUpdateRequest,id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/get/history")
    public ResponseEntity<List<ReservationResponse>> getReservationHistory()
    {
        List<ReservationResponse> response = reservationService.retrieveReservationHistory();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
