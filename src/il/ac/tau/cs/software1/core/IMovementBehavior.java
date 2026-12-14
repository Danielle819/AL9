package il.ac.tau.cs.software1.core;
import java.util.List;

import il.ac.tau.cs.software1.math.*;
import il.ac.tau.cs.software1.pacman.PacmanGameObject;

public interface IMovementBehavior {

    public Vector2 computeDirection(Vector2 playerPos, Vector2 ghostPos,  List<PacmanGameObject> objects);
    
}
