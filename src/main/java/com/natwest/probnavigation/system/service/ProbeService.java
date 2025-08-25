package com.natwest.probnavigation.system.service;


import com.natwest.probnavigation.system.domains.Direction;
import com.natwest.probnavigation.system.domains.OceanGrid;
import com.natwest.probnavigation.system.domains.Position;
import com.natwest.probnavigation.system.domains.Probe;
import com.natwest.probnavigation.system.dto.ProbeResponse;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class ProbeService {

    private final Probe probe;

    public ProbeService() {

        Set<Position> obstacles = new HashSet<>();

        obstacles.add(new Position(2, 2));

        OceanGrid grid = new OceanGrid(5, 5, obstacles);

        this.probe = new Probe(0, 0, Direction.NORTH, grid);
    }

    public ProbeResponse executeCommands(String commands) {
        for (char cmd : commands.toCharArray()) {
            switch (cmd) {
                case 'F' -> probe.moveForward();
                case 'B' -> probe.moveBackward();
                case 'L' -> probe.turnLeft();
                case 'R' -> probe.turnRight();
                default -> throw new IllegalArgumentException("Invalid command: " + cmd);
            }
        }
        return new ProbeResponse(
                probe.getPosition(),
                probe.getDirection().name(),
                probe.getVisited()
        );
    }
}