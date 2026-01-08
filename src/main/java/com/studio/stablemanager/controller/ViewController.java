package com.studio.stablemanager.controller;

import com.studio.stablemanager.model.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui")
public class ViewController {
    private final StableManager stableManager;

    public ViewController(StableManager stableManager) {
        this.stableManager = stableManager;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("stables", stableManager.getAllStables());
        return "index";
    }

    @PostMapping("/horse/add")
    public String addHorseUI(@RequestParam String stableName, @RequestParam Long id, @RequestParam String name,
                             @RequestParam int age, @RequestParam String breed, @RequestParam double price, @RequestParam double rating) {
        Stable s = stableManager.getStableById(stableName);
        if (s != null) s.getHorses().add(new Horse( name, age, breed, price, rating));
        return "redirect:/ui";
    }

    @PostMapping("/horse/delete")
    public String deleteHorseUI(@RequestParam Long idH) {
        stableManager.getAllStables().forEach(s -> s.getHorses().removeIf(h -> h.getId().equals(idH)));
        return "redirect:/ui";
    }

    @PostMapping("/stable/add")
    public String addStableUI(@RequestParam String name, @RequestParam int capacity) {
        stableManager.addStable(name, new Stable(name, capacity));
        return "redirect:/ui";
    }

    @PostMapping("/stable/delete")
    public String deleteStableUI(@RequestParam String sName) {
        stableManager.removeStable(sName);
        return "redirect:/ui";
    }
}