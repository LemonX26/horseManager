package com.studio.stablemanager.service;

import com.studio.stablemanager.model.Horse;
import com.studio.stablemanager.model.Stable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.studio.stablemanager.model.StableManager;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;

@Service
public class StableService {
    private final StableManager stableManager;

    public StableService(StableManager stableManager) {
        this.stableManager = stableManager;
    }

    private static Double averageRating(Horse horse) {
        Object avgRating = horse.getAverageRating();
        return avgRating != null ? (Double) avgRating : null;
    }

    // Implementacja Uwagi 1: Generacja CSV
    public String getStableAsCsv(String id) {
        Stable stable = stableManager.getStableById(id);
        if (stable == null) return null;

        StringBuilder sb = new StringBuilder("ID;Name;Age\n");
        for (Horse h : stable.getHorses()) {
            sb.append(h.getId()).append(";")
                    .append(h.getName()).append(";")
                    .append(h.getAge()).append("\n");
        }
        return sb.toString();
    }

    // Wyliczanie średniej oceny (Zadanie 3)
    public double getAverageRating(Long horseId) {
        return stableManager.getAllStables().stream()
                .flatMap(s -> s.getHorses().stream())
                .filter(h -> Objects.equals(h.getId(), horseId))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Koń o ID " + horseId + " nie istnieje"))
                .getAverageRating();
    }
    public void addRatingToHorse(Long horseId, Integer value) {
        stableManager.getAllStables().stream()
                .flatMap(stable -> stable.getHorses().stream())
                .filter(horse -> horse.getId() == horseId)
                .findFirst()
                .ifPresent(horse -> horse.addRating(value));
    }

    public boolean removeHorseFromAnyStable(Long horseId) {
        for (Stable s : stableManager.getAllStables()) {
            boolean removed = s.getHorses().removeIf(h -> h.getId().equals(horseId));
            if (removed) return true;
        }
        return false;
    }
}
