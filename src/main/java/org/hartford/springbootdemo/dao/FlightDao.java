package org.hartford.springbootdemo.dao;

import org.hartford.springbootdemo.model.Flight;

import java.util.List;

public interface FlightDao {
    Flight save(Flight flight);
    boolean deleteById(int id);
    List<Flight> findAll();
    Flight findById(int id);
    List<Flight>findBySourceAndDestinationAndDepartureDate(String source, String destination, String departureDate);
    Flight update(int id,Flight flight);
}

