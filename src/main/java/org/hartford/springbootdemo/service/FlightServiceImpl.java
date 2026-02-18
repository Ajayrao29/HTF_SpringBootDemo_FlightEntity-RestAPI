package org.hartford.springbootdemo.service;

import org.hartford.springbootdemo.dao.FlightDao;
import org.hartford.springbootdemo.model.Flight;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightDao flightDao;
    @Override
    public Flight save(Flight flight) {
        if (flight == null) throw new IllegalArgumentException("Flight cannot be null");
        return flightDao.save(flight);
    }

    @Override
    public boolean deleteById(int id) {
        if (id <= 0) throw new IllegalArgumentException("Invalid flight id");
        return flightDao.deleteById(id);
    }

    @Override
    public List<Flight> findAll() {
        return flightDao.findAll();
    }

    @Override
    public Flight findById(int id) {
        if (id <= 0) throw new IllegalArgumentException("Invalid flight id");
        return flightDao.findById(id);
    }

    @Override
    public List<Flight> findBySourceAndDestinationAndDepartureDate(String source, String destination, String departureDate) {
        if (source == null || source.isEmpty()) throw new IllegalArgumentException("Invalid source");
        if (destination == null || destination.isEmpty()) throw new IllegalArgumentException("Invalid destination");
        if (departureDate == null || departureDate.isEmpty()) throw new IllegalArgumentException("Invalid date");
        return flightDao.findBySourceAndDestinationAndDepartureDate(source, destination, departureDate);
    }

    @Override
    public Flight update(int id, Flight flight) {
        if (id <= 0) throw new IllegalArgumentException("Invalid flight id");
        if (flight == null) throw new IllegalArgumentException("Flight cannot be null");
        return flightDao.update(id, flight);
    }
}
