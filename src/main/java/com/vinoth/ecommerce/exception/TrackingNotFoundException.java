package com.vinoth.ecommerce.exception;

public class TrackingNotFoundException extends RuntimeException {

    public TrackingNotFoundException(Long trackingId) {
        super("Tracking detail not found with id: " + trackingId);
    }
}
