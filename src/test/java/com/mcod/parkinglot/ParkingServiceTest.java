package com.mcod.parkinglot;

import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.exception.ResourceNotFoundException;
import com.mcod.parkinglot.model.enums.BillingStatus;
import com.mcod.parkinglot.model.enums.VehicleType;
import com.mcod.parkinglot.model.request.ParkRequest;
import com.mcod.parkinglot.model.response.ParkResponse;
import com.mcod.parkinglot.model.response.UnparkResponse;
import com.mcod.parkinglot.service.ParkingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
class ParkingServiceTest {

    @Autowired
    private ParkingService parkingService;

    private ParkRequest request(String registrationNumber, VehicleType type) {
        return ParkRequest.builder().registrationNumber(registrationNumber).vehicleType(type).build();
    }

    @Test
    void parksCarInFirstFreeMediumSpot() {
        ParkResponse response = parkingService.park(request("KA04GH3456", VehicleType.CAR));

        assertNotNull(response.getParkingId());
        assertEquals("F-02", response.getSpotLabel());
    }

    @Test
    void createsVehicleWhenMissing() {
        ParkResponse response = parkingService.park(request("MH12ZZ0001", VehicleType.TRUCK));

        assertEquals("G-03", response.getSpotLabel());
    }

    @Test
    void rejectsVehicleAlreadyParked() {
        assertThrows(InvalidStateException.class,
                () -> parkingService.park(request("KA01AB1234", VehicleType.CAR)));
    }

    @Test
    void rejectsWhenNoFreeSpotForType() {
        parkingService.park(request("KA03EF9012", VehicleType.TRUCK));

        assertThrows(InvalidStateException.class,
                () -> parkingService.park(request("MH12ZZ0002", VehicleType.TRUCK)));
    }

    @Test
    void unparkGeneratesPendingFlatBill() {
        ParkResponse parked = parkingService.park(request("KA04GH3456", VehicleType.CAR));

        UnparkResponse response = parkingService.unpark(parked.getParkingId());

        assertEquals(parked.getParkingId(), response.getParkingId());
        assertEquals(0, new BigDecimal("100.00").compareTo(response.getAmount()));
        assertEquals(BillingStatus.PENDING, response.getBillingStatus());
    }

    @Test
    void unparkUnknownIdFails() {
        assertThrows(ResourceNotFoundException.class, () -> parkingService.unpark(999999L));
    }
}
