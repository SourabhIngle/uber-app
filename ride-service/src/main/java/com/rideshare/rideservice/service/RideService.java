package com.rideshare.rideservice.service;

import com.rideshare.rideservice.dto.RideRequest;
import com.rideshare.rideservice.dto.RideResponse;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface RideService {
    @Nullable RideResponse requestRide(@Valid RideRequest rideRequest);

    @Nullable RideResponse getRideById(String rideId);

    @Nullable List<RideResponse> getRidesByRider(String riderId);

    @Nullable RideResponse startRide();

    @Nullable RideResponse completeRide(String rideId);

    @Nullable RideResponse cancelRide(String rideId);
}
