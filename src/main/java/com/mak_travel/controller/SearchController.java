package com.mak_travel.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SearchController {

    @GetMapping("/search")
    public Map<String, Object> search(
            @RequestParam(defaultValue = "Flight") String service,
            @RequestParam(defaultValue = "Round Trip") String tripType,
            @RequestParam(defaultValue = "Regular Fare") String fareType,
            @RequestParam(defaultValue = "DAC") String origin,
            @RequestParam(defaultValue = "CXB") String destination,
            @RequestParam(defaultValue = "") String date,
            @RequestParam(defaultValue = "") String returnDate,
            @RequestParam(defaultValue = "1") int passengers
    ) {
        int mult = Math.max(1, passengers);

        Map<String, Object> saver = new LinkedHashMap<>();
        saver.put("title", origin + " -> " + destination + " (" + service + " Saver)");
        saver.put("carrier", "Biman Bangladesh Airlines");
        saver.put("fare", 4800 * mult);
        saver.put("currency", "BDT");
        saver.put("tripType", tripType);
        saver.put("fareType", fareType);

        Map<String, Object> flex = new LinkedHashMap<>();
        flex.put("title", origin + " -> " + destination + " (" + service + " Flex)");
        flex.put("carrier", "US-Bangla Airlines");
        flex.put("fare", 6200 * mult);
        flex.put("currency", "BDT");
        flex.put("tripType", tripType);
        flex.put("fareType", fareType);

        Map<String, Object>[] results = new LinkedHashMap[]{
                (LinkedHashMap<String, Object>) saver,
                (LinkedHashMap<String, Object>) flex
        };

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("service", service);
        response.put("date", date);
        response.put("returnDate", returnDate);
        response.put("count", results.length);
        response.put("results", results);
        return response;
    }
}
