package com.studio.stablemanager.model;

import java.util.ArrayList;
import java.util.List;

public class Stable {
    private Long id;
    private String stableName;
    private int maxCapacity;
    private List<Horse> horses = new ArrayList<>();

    public Stable() {}

    public Stable(String stableName, int maxCapacity) {
        this.stableName = stableName;
        this.maxCapacity = maxCapacity;
    }

    public String getStableName() { return stableName; }
    public void setStableName(String stableName) { this.stableName = stableName; }
    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }
    public List<Horse> getHorses() { return horses; }
    public int getCurrentLoad() { return horses.size(); }

    public void addHorse(Horse h) {
        if (horses.size() < maxCapacity) {
            horses.add(h);
        }
    }

    public Long getId() {
        return id;
    }
}