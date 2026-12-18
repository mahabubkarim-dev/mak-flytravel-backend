package com.mak_travel.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SearchController {

    @GetMapping("/search")
    public Map<String, Object> search(
            @RequestParam(defaultValue = "Flight") String service,
            @RequestParam(defaultValue = "Round Trip") String tripType,
            @RequestParam(defaultValue = "DAC") String origin,
            @RequestParam(defaultValue = "CXB") String destination,
            @RequestParam(defaultValue = "1") int passengers
    ) {
        int mult = Math.max(1, passengers);
        List> results = List.of(
                Map.of(
                        "title", origin + " → " + destination + " (" + service + " Saver)",
                        "carrier", "Biman Bangladesh Airlines",
                        "fare", 4800 * mult,
                        "currency", "BDT",
                        "tripType", tripType
                ),
                Map.of(
                        "title", origin + " → " + destination + " (" + service + " Flex)",
                        "carrier", "US-Bangla Airlines",
                        "fare", 6200 * mult,
                        "currency", "BDT",
                        "tripType", tripType
                )
        );
        return Map.of("service", service, "count", results.size(), "results", results);
    }
}
