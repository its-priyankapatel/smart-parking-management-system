package com.smart_parking.smart_parking.controller;

import com.smart_parking.smart_parking.dto.ParkingSlotRequest;
import com.smart_parking.smart_parking.dto.ParkingSlotResponse;
import com.smart_parking.smart_parking.service.ParkingSlotService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parking-slot")
public class ParkingSlotController {
    private final ParkingSlotService parkingSlotService;
    public ParkingSlotController(ParkingSlotService parkingSlotService)
    {
        this.parkingSlotService=parkingSlotService;
    }

    @PostMapping("/create")
    public ResponseEntity<ParkingSlotResponse> createParkingSlot(@RequestBody ParkingSlotRequest parkingSlotRequest)
    {
       ParkingSlotResponse response = parkingSlotService.addParkingSlot(parkingSlotRequest);
       return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/get")
    public ResponseEntity<List<ParkingSlotResponse>> getParkingSlot()
    {
        List<ParkingSlotResponse> response = parkingSlotService.retrieveParkingSlot();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{id}/get")
    public ResponseEntity<ParkingSlotResponse> getParkingSlotById(@PathVariable Long id)
    {
        ParkingSlotResponse response = parkingSlotService.retrieveParkingSlotById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/floor/{floorId}/get")
    public ResponseEntity<List<ParkingSlotResponse>>getParkingSlotByFloorId(@PathVariable Long floorId)
    {
        List<ParkingSlotResponse> response = parkingSlotService.retrieveParkingSlotByFloorId(floorId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/available")
    public ResponseEntity<List<ParkingSlotResponse>> getAvailableSlots()
    {
        List<ParkingSlotResponse> responses = parkingSlotService.retrieveParkingSlot();
        return ResponseEntity.status(HttpStatus.OK).body(responses);
    }
}
