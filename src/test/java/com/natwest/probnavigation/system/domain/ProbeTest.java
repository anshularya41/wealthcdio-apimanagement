package com.natwest.probnavigation.system.domain;

import com.natwest.probnavigation.system.domains.Direction;
import com.natwest.probnavigation.system.domains.OceanGrid;
import com.natwest.probnavigation.system.domains.Position;
import com.natwest.probnavigation.system.domains.Probe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProbeTest {

    private Probe probe;

    @BeforeEach
    void setup() {
        OceanGrid grid = new OceanGrid(5, 5, Set.of(new Position(2,2))); // obstacle at (2,2)
         probe = new Probe(0, 0,Direction.NORTH,grid);
    }

    @Test
    void testMoveForward() {
        probe.moveForward();
        assertEquals(new Position(0,1), probe.getPosition());
    }

    @Test
    void testMoveBackward() {
        probe.moveBackward();
        assertEquals(new Position(0,0), probe.getPosition());
    }

    @Test
    void testTurnLeftAndRight() {
        probe.turnLeft();
        assertEquals(Direction.WEST, probe.getDirection());

        probe.turnRight();
        assertEquals(Direction.NORTH, probe.getDirection());
    }

    @Test
    void testObstaclePreventsMovement() {
        Probe probe = new Probe(
                2, 1,
                Direction.NORTH,
                new OceanGrid(5,5, Set.of(new Position(2,2)))
        );
        probe.moveForward();
        assertEquals(new Position(2,1), probe.getPosition(), "Probe should not move into obstacle");
    }

    @Test
    void testVisitedPositionsTracking() {
        probe.moveForward();
        probe.moveForward();
        assertTrue(probe.getVisitedPositions().contains(new Position(0,2)));
        assertEquals(3, probe.getVisitedPositions().size());
    }
}