package com.parcel;

public class Parcel {
    private ParcelStatus status;

    public Parcel() {
        this.status = ParcelStatus.ORDERED;
    }

    public ParcelStatus getStatus() {
        return status;
    }

    public void updateStatus(ParcelStatus newStatus) {
        if (!isValidTransition(status, newStatus)) {
            throw new IllegalArgumentException("Invalid status update");
        }
        status = newStatus;
    }

    private boolean isValidTransition(ParcelStatus current, ParcelStatus next) {
        switch (current) {
            case ORDERED:
                return next == ParcelStatus.SHIPPED;

            case SHIPPED:
                return next == ParcelStatus.OUT_FOR_DELIVERY || next == ParcelStatus.RETURNED;

            case OUT_FOR_DELIVERY:
                return next == ParcelStatus.DELIVERED || next == ParcelStatus.RETURNED;

            default:
                return false;
        }
    }
}