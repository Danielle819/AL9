package il.ac.tau.cs.software1.pacman;

import il.ac.tau.cs.software1.components.ImageComponent;

public class PacmanObjectFactory {
	
	public static PacmanGameObject spawnObstacle(PacmanGridComponent location) {
		return new PacmanObstacle(location);
	}
	
	public static PacmanGameObject spawnPlayer(PacmanGridComponent location) {
		return new PacmanPlayer(location);
	}
	
	public static PacmanGameObject spawnBonusDot(PacmanGridComponent location) {
		return new PacmanBonusDot(location);
	}

	public static PacmanGameObject spawnCatGhost(PacmanGridComponent location) {
		PacmanGhost ghost = new PacmanGhost(location, new ImageComponent("cat"));
		return ghost;
	}

}
