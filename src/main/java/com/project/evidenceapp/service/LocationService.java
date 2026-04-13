package com.project.evidenceapp.service;

import com.project.evidenceapp.entity.Location;
import java.util.List;

public interface LocationService {
    Location createLocation(Location location);

    Location getLocationById(Integer locationId);

    List<Location> getAllLocations();

    Location updateLocation(Integer locationId, Location location);

    void deleteLocation(Integer locationId);

    List<Location> searchLocationsByName(String keyword);
}
