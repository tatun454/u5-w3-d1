package com.jason.u5_w3_d1.service;

import com.jason.u5_w3_d1.entities.Trip;
import com.jason.u5_w3_d1.exceptions.NotFoundException;
import com.jason.u5_w3_d1.repositories.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripService {

    @Autowired
    private TripRepository tripRepository;

    public Trip findById(Long id) {
        return tripRepository.findById(id).orElseThrow(() -> new NotFoundException("Trip not found"));
    }

    public Trip save(Trip t) {
        return tripRepository.save(t);
    }

    public List<Trip> findAll() {
        return tripRepository.findAll();
    }

    public Trip findByIdAndUpdate(Long id, Trip body) {
        Trip existing = findById(id);
        existing.setDestination(body.getDestination());
        existing.setDate(body.getDate());
        existing.setStatus(body.getStatus());
        return tripRepository.save(existing);
    }

    public void findByIdAndDelete(Long id) {
        Trip existing = findById(id);
        tripRepository.delete(existing);
    }
}
