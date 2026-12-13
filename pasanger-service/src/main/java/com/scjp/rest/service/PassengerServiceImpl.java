package com.scjp.rest.service;

import com.scjp.rest.model.Passenger;
import jakarta.ws.rs.core.Cookie;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MultivaluedMap;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class PassengerServiceImpl implements PasangerService {
    List<Passenger> passengers = new ArrayList<>();
    int currentId = 200;

    @Override
    public List<Passenger> getPassengers(int start, int size) {
        return passengers;
    }

    @Override
    public void addPassenger(String firstName, String lastName, String agent, HttpHeaders headers) {
        System.out.println("Adding passenger " + firstName + " " + lastName + " " + agent);

        MultivaluedMap<String, String> map = headers.getRequestHeaders();
        Set<String> keySet = map.keySet();
        for (String key : keySet) {
           System.out.println(headers.getRequestHeader(key));
        }

        Map<String, Cookie> cookies = headers.getCookies();
        Set<String> keySetCoolie = cookies.keySet();
        for (String cookieKeys:keySetCoolie){
            System.out.println("*********************");
            System.out.println("keys: "+cookieKeys);
            System.out.println("cookieKeys:" +cookies.get(cookieKeys).getValue());

        }


    }

   @Override
    public Passenger addPassenger(Passenger passenger) {
        passenger.setId(currentId++);
        passengers.add(passenger);
        return passenger;
    }


}
