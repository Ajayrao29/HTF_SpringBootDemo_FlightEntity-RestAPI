package org.hartford.springbootdemo.controller;

import org.hartford.springbootdemo.model.Flight;
import org.hartford.springbootdemo.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {
    @Autowired
    FlightService flightService;

    @PostMapping
    public Flight addFlight(@RequestBody Flight flight){
        return flightService.save(flight);
    }

    @DeleteMapping("/{id}")
    public boolean removeFlight(@PathVariable int id){
        return flightService.deleteById(id);
    }

    @GetMapping
    public List<Flight> getAllFlights(){
        return flightService.findAll();
    }

    @GetMapping("/{id}")
    public Flight getFlight(@PathVariable int id){
        return flightService.findById(id);
    }

    @GetMapping("/search")
    public List<Flight> getFlightsSrcDestDepart(@RequestParam String source, @RequestParam String destination, @RequestParam String departureDate){
        return flightService.findBySourceAndDestinationAndDepartureDate(source, destination, departureDate);
    }

    @PutMapping("/{id}")
    public Flight updateFlight(@PathVariable int id, @RequestBody Flight flight){
        return flightService.update(id, flight);
    }
}