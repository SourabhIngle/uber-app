package com.rideshare.rideservice.service;

import com.rideshare.rideservice.dto.RideRequest;
import com.rideshare.rideservice.dto.RideResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class RideServiceImp implements RideService{
    @Override
    public @Nullable RideResponse requestRide(RideRequest rideRequest) {
        return null;
    }

    @Override
    public @Nullable RideResponse getRideById(String rideId) {
        return null;
    }

    @Override
    public @Nullable List<RideResponse> getRidesByRider(String riderId) {
        return List.of();
    }

    @Override
    public @Nullable RideResponse startRide() {
        return null;
    }

    @Override
    public @Nullable RideResponse completeRide(String rideId) {
        return null;
    }

    @Override
    public @Nullable RideResponse cancelRide(String rideId) {
        return null;
    }
}
