package org.x1ron1k.controller;

import org.x1ron1k.model.Monitor;
import org.x1ron1k.repo.MonitorRepo;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/monitor")
public class MonitorApiController {

    private final MonitorRepo repo;

    public MonitorApiController(MonitorRepo repo) {
        this.repo = repo;
    }

    @PostMapping("/save")
    public Monitor save(@RequestBody Monitor monitor) {

        repo.findByFloorAndRoomAndNumber(
                monitor.getFloor(), monitor.getRoom(), monitor.getNumber()
        ).ifPresent(ex -> monitor.setId(ex.getId()));

        return repo.save(monitor);
    }

    @GetMapping("/{floor}/{room}/{number}")
    public Monitor get(@PathVariable int floor,
                       @PathVariable int room,
                       @PathVariable int number) {

        return repo.findByFloorAndRoomAndNumber(floor, room, number)
                .orElse(null);
    }
}