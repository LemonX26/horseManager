package com.studio.stablemanager.controller;

import com.studio.stablemanager.exceptions.StableNotFoundException;
import com.studio.stablemanager.model.Horse;
import com.studio.stablemanager.model.Stable;
import com.studio.stablemanager.model.StableManager;
import com.studio.stablemanager.service.InvalidDataException;

import com.studio.stablemanager.service.StableService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StableController {
    private final StableManager stableManager;
    private final StableService stableService;

    public StableController(StableManager stableManager, StableService stableService) {
        this.stableManager = stableManager;
        this.stableService = stableService;
    }

    @PostMapping("/horse")
    public ResponseEntity<String> addHorse(@RequestBody Horse horse, @RequestParam String stableId) {
        Stable s = stableManager.getStableById(stableId);
        if (s == null) return ResponseEntity.notFound().build();
        s.getHorses().add(horse);
        return ResponseEntity.status(201).body("Dodano");
    }

    @DeleteMapping("/horse/{id}")
    public ResponseEntity<Void> deleteHorse(@PathVariable Long id) {
        stableManager.getAllStables().forEach(s -> s.getHorses().removeIf(h -> h.getId().equals(id)));
        return ResponseEntity.ok().build();
    }

    @GetMapping("/stable")
    public List<Stable> getAll() { return stableManager.getAllStables(); }

    // 7. GET /api/stable/:id/csv - plik CSV
    @GetMapping(value = "/stable/{id}/csv", produces = "text/csv")
    public ResponseEntity<String> getStableCsv(@PathVariable String id) {
        String csv = stableService.getStableAsCsv(id);
        if (csv == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=stable.csv")
                .body(csv);
    }

    @GetMapping("/stable/{id}/fill")
    public String getFill(@PathVariable String id) {
        Stable s = stableManager.getStableById(id);
        if (s == null) return "404";
        return "Zapełnienie: " + ((double)s.getCurrentLoad()/s.getMaxCapacity()*100) + "%";
    }
}

