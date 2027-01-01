package com.rideshare.locationservice.service;

import com.rideshare.locationservice.dto.DriverLocationRequest;
import com.rideshare.locationservice.dto.NearByDriverResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface LocationService {
    void updateDriverLocation(DriverLocationRequest driverLocationRequest);

    @Nullable List<NearByDriverResponse> findNearbyDrivers(double latitude, double longitude, double radius);

    void removeDriver(String driverId);
}
