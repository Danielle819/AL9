package il.ac.tau.cs.software1.core;

import java.util.List;
import java.util.Random;

import il.ac.tau.cs.software1.math.Vector2;
import il.ac.tau.cs.software1.pacman.PacmanGameObject;

public class RandomMove implements IMovementBehavior {
    public Vector2 computeDirection(Vector2 playerPos, Vector2 ghostPos,  List<PacmanGameObject> objects){
        Random rand = new Random();
        int direction = rand.nextInt(0, 4);
        switch(direction) {
            case 0:
                return new Vector2(-1, 0); // left
            case 1:
                return new Vector2(1, 0); // right
            case 2:
                return new Vector2(0, -1); // down  
            case 3:
                return new Vector2(0, 1); // up 
        }
        return new Vector2(-1, 0);
    }

    public void main(String[] args){
        Random rand = new Random();
        for(int i = 0; i< 10; i++){
            System.out.println(rand.nextInt(0, 4));
        }
    }
}
