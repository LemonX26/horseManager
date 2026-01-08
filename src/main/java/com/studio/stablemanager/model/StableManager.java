package com.studio.stablemanager.model;

import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class StableManager {

    private final List<Stable> stables = new ArrayList<>();

    public List<Stable> getAllStables() {
        return stables; // ZWRACAJ REFERENCJĘ
    }

    public void removeStableById(Long id) {
        stables.removeIf(s -> s.getId().equals(id));
    }

    public boolean removeHorseById(Long horseId) {
        for (Stable s : stables) {
            boolean removed = s.getHorses().removeIf(h -> h.getId().equals(horseId));
            if (removed) return true;
        }
        return false;
    }

    public void addStable(String stableName, Stable westernStable) {
        stables.add(westernStable);
    }

    public Stable getStableById(String stableName) {
        for (Stable s : stables) {
            if (s.getStableName().equals(stableName)) {
                return s;
            }
        }
        return null;
    }

    public void deleteStable(String sName) {
        stables.removeIf(s -> s.getStableName().equals(sName));
    }

    public void removeStable(String sName) {
        stables.removeIf(s -> s.getStableName().equals(sName));
    }
}
