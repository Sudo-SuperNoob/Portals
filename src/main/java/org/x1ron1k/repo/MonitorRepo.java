package org.x1ron1k.repo;

import org.x1ron1k.model.Monitor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MonitorRepo extends JpaRepository<Monitor, Long> {
    Optional<Monitor> findByFloorAndRoomAndNumber(int floor, int room, int number);
}
