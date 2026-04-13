package com.project.evidenceapp.service.impl;

import com.project.evidenceapp.entity.Location;
import com.project.evidenceapp.repository.LocationRepository;
import com.project.evidenceapp.service.LocationService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationServiceImpl implements LocationService {

    private final LocationRepository locationRepository;

    @Override
    public Location createLocation(Location location) {
        return locationRepository.save(location);
    }

    @Override
    public Location getLocationById(Integer locationId) {
        return locationRepository.findById(locationId)
                .orElseThrow(() -> new EntityNotFoundException("Location not found with id: " + locationId));
    }

    @Override
    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    @Override
    public Location updateLocation(Integer locationId, Location location) {
        Location existing = getLocationById(locationId);
        existing.setLocationName(location.getLocationName());
        return locationRepository.save(existing);
    }

    @Override
    public void deleteLocation(Integer locationId) {
        Location existing = getLocationById(locationId);
        locationRepository.delete(existing);
    }

    @Override
    public List<Location> searchLocationsByName(String keyword) {
        return locationRepository.findByLocationNameContainingIgnoreCase(keyword);
    }
}
