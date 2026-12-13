package com.mcod.parkinglot;

import com.mcod.parkinglot.manager.SpotManager;
import com.mcod.parkinglot.model.enums.VehicleType;
import com.mcod.parkinglot.model.request.ParkRequest;
import com.mcod.parkinglot.model.response.ParkResponse;
import com.mcod.parkinglot.service.ParkingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class ParkingConcurrencyTest {

    private static final long FIRST_FREE_MEDIUM_SPOT_ID = 5L;

    @Autowired
    private ParkingService parkingService;

    @Autowired
    private SpotManager spotManager;

    @Autowired
    private TransactionTemplate transactionTemplate;

    @Test
    void parkSkipsSpotLockedByAnotherTransaction() throws Exception {
        CountDownLatch spotLocked = new CountDownLatch(1);
        CountDownLatch parkDone = new CountDownLatch(1);

        CompletableFuture<Void> holder = CompletableFuture.runAsync(() ->
                transactionTemplate.executeWithoutResult(tx -> {
                    spotManager.findByIdForUpdate(FIRST_FREE_MEDIUM_SPOT_ID);
                    spotLocked.countDown();
                    await(parkDone);
                    tx.setRollbackOnly();
                }));

        assertTrue(spotLocked.await(5, TimeUnit.SECONDS));

        ParkResponse response = assertTimeoutPreemptively(Duration.ofSeconds(5), () ->
                transactionTemplate.execute(tx -> {
                    tx.setRollbackOnly();
                    return parkingService.park(ParkRequest.builder()
                            .registrationNumber("KA04GH3456")
                            .vehicleType(VehicleType.CAR)
                            .build());
                }));

        parkDone.countDown();
        holder.get(5, TimeUnit.SECONDS);

        assertEquals("S-01", response.getSpotLabel());
    }

    private static void await(CountDownLatch latch) {
        try {
            latch.await(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
