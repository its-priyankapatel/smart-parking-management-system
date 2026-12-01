package com.smart_parking.smart_parking.controller;

import com.smart_parking.smart_parking.dto.ParkingFloorRequest;
import com.smart_parking.smart_parking.dto.ParkingFloorResponse;
import com.smart_parking.smart_parking.service.ParkingFloorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parking-floor")
public class ParkingFloorController {
   private final ParkingFloorService parkingFloorService;
   public ParkingFloorController(ParkingFloorService parkingFloorService)
   {
       this.parkingFloorService=parkingFloorService;
   }
   @PostMapping("/create")
    public ResponseEntity<ParkingFloorResponse> createParkingFloor(@RequestBody ParkingFloorRequest parkingFloorRequest)
   {
      ParkingFloorResponse response = parkingFloorService.addParkingFloor(parkingFloorRequest);
      return ResponseEntity.status(HttpStatus.CREATED).body(response);
   }
   @GetMapping("/get")
   public ResponseEntity<List<ParkingFloorResponse>> getParkingFloors()
   {
     List<ParkingFloorResponse> response = parkingFloorService.retrieveParkingFloor();
     return ResponseEntity.status(HttpStatus.OK).body(response);
   }

   @GetMapping("/{id}/get")
   public ResponseEntity<ParkingFloorResponse> getParkingFloorById(@PathVariable Long id)
   {
       ParkingFloorResponse response = parkingFloorService.retrieveParkingFloorById(id);
       return ResponseEntity.status(HttpStatus.OK).body(response);
   }
   @GetMapping("/location/{id}/get")
   public ResponseEntity<List<ParkingFloorResponse>> getParkingFloorByLocationId(@PathVariable Long id)
   {
       List<ParkingFloorResponse> responses = parkingFloorService.retrieveParkingFloorByLocationId(id);
       return ResponseEntity.status(HttpStatus.OK).body(responses);
   }
}
