package com.rideshare.rideservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideRequest {

    @NotBlank(message = "Rider id is required")
    private String riderId;

    @NotBlank(message = "Pickup Latitude is required")
    private double pickupLatitude;

    @NotBlank(message = "Pickup Longitude is required")
    private double pickupLongitude;

    @NotBlank(message = "Pickup Address is required")
    private String pickupAddress;

    @NotBlank(message = "Drop Latitude is required")
    private double dropLatitude;

    @NotBlank(message = "Drop Longitude is required")
    private double dropLongitude;

    @NotBlank(message = "Drop Address is required")
    private String dropAddress;

}
