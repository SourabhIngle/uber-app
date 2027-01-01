package com.rideshare.locationservice.service;

import com.rideshare.locationservice.dto.DriverLocationRequest;
import com.rideshare.locationservice.dto.NearByDriverResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.data.geo.*;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class LocationServiceImp implements LocationService {

    private final RedisTemplate<String, String> redisTemplate;

    //Redis key for all driver locations
    private static final String DRIVER_GEO_KEY = "driver:locations";

    /*
     * Update driver location in Radis.
     * Calling every 3 seconds by driver's phone
     * Map to Redis GEOADD command
     * */


    public void updateDriverLocation(DriverLocationRequest driverLocationRequest) {
        log.info("Updating location for driver: {}", driverLocationRequest.getDriverId());

        Point driverPoint = new Point(
                driverLocationRequest.getLongitude(),
                driverLocationRequest.getLatitude()
                );

        redisTemplate.opsForGeo().add(
                DRIVER_GEO_KEY,
                driverPoint,
                driverLocationRequest.getDriverId());

        log.info("Location updated for driver: {}", driverLocationRequest.getDriverId());
    }


    /*
    * Find near by derives within given radius
    * Called by Matching Service on ride request
    * Maps to Redis GEORADIUS command.
    * */


    public @Nullable List<NearByDriverResponse> findNearbyDrivers(double latitude, double longitude, double radiusInKm) {
    log.info("Finding drivers near lat: {} long: {} within {}km",latitude,longitude,radiusInKm);

        Circle searchArea = new Circle(new Point(longitude,latitude),
                                        new Distance(radiusInKm, Metrics.KILOMETERS));

        GeoResults<RedisGeoCommands.GeoLocation<String>> results =
                    redisTemplate.opsForGeo().radius(
                            DRIVER_GEO_KEY,
                            searchArea,
                            org.springframework.data.redis.connection.RedisGeoCommands.GeoRadiusCommandArgs
                                    .newGeoRadiusArgs()
                                    .includeCoordinates()
                                    .includeDistance()
                                    .sortAscending()
                                    .limit(10)
                    );

        List<NearByDriverResponse> nearByDrivers = new ArrayList<>();

        if (results != null) {
            results.getContent().forEach( result -> {
                org.springframework.data.redis.connection.RedisGeoCommands.GeoLocation<String> location = result.getContent();
                nearByDrivers.add(new NearByDriverResponse(
                        location.getName(),
                        location.getPoint().getY(),
                        location.getPoint().getX(),
                        result.getDistance().getValue()
                ));
            });
        }
        log.info("Found {} drivers nearby", nearByDrivers.size());
        return nearByDrivers;

    }

    /*Remove driver when they go offline
      Map to redis ZREM command.
     */
    public void removeDriver(String driverId) {
        log.info("Remove driver : {} ", driverId);
        redisTemplate.opsForGeo().remove(DRIVER_GEO_KEY,driverId);

    }
}
