package com.parcel;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ParcelTest {

    @Test
    void testValidFlow() {
        Parcel parcel = new Parcel();
        parcel.updateStatus(ParcelStatus.SHIPPED);
        parcel.updateStatus(ParcelStatus.OUT_FOR_DELIVERY);
        parcel.updateStatus(ParcelStatus.DELIVERED);

        assertEquals(ParcelStatus.DELIVERED, parcel.getStatus());
    }

    @Test
    void testInvalidTransition() {
        Parcel parcel = new Parcel();

        assertThrows(IllegalArgumentException.class, () -> {
            parcel.updateStatus(ParcelStatus.DELIVERED);
        });
    }
}

