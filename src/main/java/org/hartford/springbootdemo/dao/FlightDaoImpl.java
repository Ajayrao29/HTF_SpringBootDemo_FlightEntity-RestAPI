package org.hartford.springbootdemo.dao;

import org.hartford.springbootdemo.model.Flight;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class FlightDaoImpl implements FlightDao{

  List<Flight> flights = new ArrayList<>();
    @Override
    public Flight save(Flight flight) {
        flights.add(flight);
        return flight;
    }

    @Override
    public boolean deleteById(int id) {
        return flights.removeIf(f -> f.getId() == id);
    }

    @Override
    public List<Flight> findAll() {
        return flights;
    }

    @Override
    public Flight findById(int id) {
        return flights.stream()
                .filter(f -> f.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Flight> findBySourceAndDestinationAndDepartureDate(String source, String destination, String departureDate) {
        return flights.stream()
                .filter(f -> f.getSource().equalsIgnoreCase(source) && 
                             f.getDestination().equalsIgnoreCase(destination) && 
                             f.getDepartureDate().equalsIgnoreCase(departureDate))
                .toList();
    }

    @Override
    public Flight update(int id, Flight flight) {
        return flights.stream()
                .filter(f -> f.getId() == id)
                .findFirst()
                .map(f -> {
                    flight.setId(id);
                    flights.set(flights.indexOf(f), flight);
                    return flight;
                })
                .orElse(null);
    }
}
