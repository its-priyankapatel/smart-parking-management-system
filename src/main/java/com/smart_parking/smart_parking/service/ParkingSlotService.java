package com.smart_parking.smart_parking.service;

import com.smart_parking.smart_parking.dto.ParkingSlotRequest;
import com.smart_parking.smart_parking.dto.ParkingSlotResponse;

import java.util.List;

public interface ParkingSlotService {
    ParkingSlotResponse addParkingSlot(ParkingSlotRequest parkingSlotRequest);
    List<ParkingSlotResponse> retrieveParkingSlot();
    ParkingSlotResponse retrieveParkingSlotById(Long id);
    List<ParkingSlotResponse> retrieveParkingSlotByFloorId(Long id);
    List<ParkingSlotResponse> retrieveAvailableSlots();
}
