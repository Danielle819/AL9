package il.ac.tau.cs.software1.core;

import java.util.List;

import il.ac.tau.cs.software1.math.Vector2;
import il.ac.tau.cs.software1.pacman.PacmanGameObject;

public class NaiveChase implements IMovementBehavior {
    public Vector2 computeDirection(Vector2 playerPos, Vector2 ghostPos,  List<PacmanGameObject> objects){
        if (playerPos.x < ghostPos.x) {
         // Pacman is to the left, try left first, then up, down, right
            return new Vector2(-1, 0);
        
        } else if  (playerPos.x > ghostPos.x) {
            return new Vector2(1, 0); // right
        } else if (playerPos.y < ghostPos.y) {
            return new Vector2(0, -1); // down    
        } else {
            return new Vector2(0, 1); // up 
        }
    }
}
