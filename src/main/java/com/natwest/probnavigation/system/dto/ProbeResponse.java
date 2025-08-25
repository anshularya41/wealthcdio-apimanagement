package com.natwest.probnavigation.system.dto;

import com.natwest.probnavigation.system.domains.Position;

import java.util.Set;

public class ProbeResponse {
    private Position finalPosition;
    private String direction;
    private Set<Position> visited;

    public ProbeResponse(Position finalPosition, String direction, Set<Position> visited) {
        this.finalPosition = finalPosition;
        this.direction = direction;
        this.visited = visited;
    }

    public Position getFinalPosition() {
        return finalPosition;
    }

    public String getDirection() {
        return direction;
    }

    public Set<Position> getVisited() {
        return visited;
    }
}
