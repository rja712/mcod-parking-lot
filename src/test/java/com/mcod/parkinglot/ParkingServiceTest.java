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
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
class ParkingServiceTest {

    @Autowired
    private ParkingService parkingService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private ParkRequest request(String registrationNumber, VehicleType type) {
        return ParkRequest.builder().registrationNumber(registrationNumber).vehicleType(type).build();
    }

    @Test
    void parksCarInFirstFreeMediumSpot() {
        ParkResponse response = parkingService.park(request("KA04GH3456", VehicleType.CAR));

        assertNotNull(response.getTicketId());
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

        UnparkResponse response = parkingService.unpark(parked.getTicketId());

        assertEquals(parked.getTicketId(), response.getTicketId());
        assertEquals(0, new BigDecimal("100.00").compareTo(response.getAmount()));
        assertEquals(BillingStatus.PENDING, response.getBillingStatus());
    }

    @Test
    void unparkUnknownIdFails() {
        assertThrows(ResourceNotFoundException.class, () -> parkingService.unpark(UUID.randomUUID()));
    }

    @Test
    void unparkRetryReturnsSameBill() {
        ParkResponse parked = parkingService.park(request("KA04GH3456", VehicleType.CAR));

        UnparkResponse first = parkingService.unpark(parked.getTicketId());
        UnparkResponse retry = parkingService.unpark(parked.getTicketId());

        assertEquals(first, retry);
    }

    @Test
    void unparkSeededClosedTicketReturnsItsBill() {
        UnparkResponse response = parkingService.unpark(UUID.fromString("00000000-0000-0000-0000-000000000001"));

        assertEquals(0, new BigDecimal("50.00").compareTo(response.getAmount()));
        assertEquals(BillingStatus.PAID, response.getBillingStatus());
    }

    @Test
    void secondActivePricingStrategyIsRejected() {
        assertThrows(DataIntegrityViolationException.class, () -> jdbcTemplate.update(
                "UPDATE pricing_strategy_config SET active = TRUE WHERE name = 'Standard hourly'"));
    }

    @Test
    void falseActiveFlagIsRejected() {
        assertThrows(DataIntegrityViolationException.class, () -> jdbcTemplate.update(
                "UPDATE pricing_strategy_config SET active = FALSE WHERE name = 'Standard hourly'"));
    }

    @Test
    void unparkUsesActiveStrategyFromDatabase() {
        jdbcTemplate.update("UPDATE pricing_strategy_config SET active = NULL WHERE active = TRUE");
        jdbcTemplate.update("UPDATE pricing_strategy_config SET active = TRUE WHERE name = 'Standard hourly'");

        UnparkResponse response = parkingService.unpark(UUID.fromString("00000000-0000-0000-0000-000000001000"));

        long minutes = Duration.between(response.getStartTime(), response.getEndTime()).toMinutes();
        long billedHours = Math.max(1, (minutes + 59) / 60);
        assertEquals(0, new BigDecimal("40.00").multiply(BigDecimal.valueOf(billedHours)).compareTo(response.getAmount()));
    }
}
