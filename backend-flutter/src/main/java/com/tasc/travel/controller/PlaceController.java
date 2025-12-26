package com.tasc.travel.controller;

import com.tasc.travel.model.Place;
import com.tasc.travel.service.PlaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PlaceController {

    private final PlaceService placeService;

    @GetMapping("/getAllPlace")
    public ResponseEntity<List<Place>> getAllPlace() {
        return ResponseEntity.ok(placeService.getAllPlace());
    }
}
