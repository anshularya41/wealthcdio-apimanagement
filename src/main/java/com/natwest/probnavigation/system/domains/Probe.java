package com.natwest.probnavigation.system.domains;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Probe {
    private Position position;
    private Direction direction;
    private final OceanGrid grid;
    private final Set<Position> visited = new HashSet<>();

    public Probe(int x, int y, Direction direction, OceanGrid grid) {
        this.position = new Position(x, y);
        this.direction = direction;
        this.grid = grid;
        visited.add(position);
    }

    public void moveForward() {
        attemptMove(direction);
    }

    public void moveBackward() {
        attemptMove(direction.opposite());
    }

    private void attemptMove(Direction dir) {
        Position newPos = new Position(
                position.getX() + dir.dx,
                position.getY() + dir.dy
        );

        if (grid.isWithinBounds(newPos) && !grid.hasObstacle(newPos)) {
            position = newPos;
            visited.add(newPos);
        }
    }

    public void turnLeft() {
        direction = direction.left();
    }

    public void turnRight() {
        direction = direction.right();
    }

    public Position getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }

    public Set<Position> getVisited() {
        return visited;
    }

    public Set<Position> getVisitedPositions() {
        return Collections.unmodifiableSet(visited);
    }
}
