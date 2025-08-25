package com.natwest.probnavigation.system.domains;

import java.util.Set;

public class OceanGrid {
    private final int width;
    private final int height;
    private final Set<Position> obstacles;

    public OceanGrid(int width, int height, Set<Position> obstacles) {
        this.width = width;
        this.height = height;
        this.obstacles = obstacles;
    }

    public boolean isWithinBounds(Position position) {
        return position.getX() >= 0 && position.getX() < width &&
                position.getY() >= 0 && position.getY() < height;
    }

    public boolean hasObstacle(Position position) {
        return obstacles.contains(position);
    }
}
