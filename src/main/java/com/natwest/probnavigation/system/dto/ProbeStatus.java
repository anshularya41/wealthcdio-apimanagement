package com.natwest.probnavigation.system.dto;

import com.natwest.probnavigation.system.domains.Direction;
import com.natwest.probnavigation.system.domains.Position;

import java.util.List;

public class ProbeStatus {
    private Position position;
    private Direction direction;
    private List<Position> visited;

    public ProbeStatus(Position pos, Direction dir, List<Position> visited) {
        this.position = pos;
        this.direction = dir;
        this.visited = visited;
    }

    public Position getPosition() {
        return position;
    }
    public Direction getDirection() {
        return direction;
    }

    public List<Position> getVisited() {
        return visited;
    }
}