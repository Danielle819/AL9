package il.ac.tau.cs.software1.pacman;

import java.util.List;

import il.ac.tau.cs.software1.components.ImageComponent;
import il.ac.tau.cs.software1.core.CollisionDetection;
import il.ac.tau.cs.software1.core.GameObject;
import il.ac.tau.cs.software1.math.Vector2;

public class PacmanGhost extends PacmanGameObject { 
    protected PacmanPlayer player;
    protected List<PacmanGameObject> objects;

    public PacmanGhost(PacmanGridComponent initialPosition, ImageComponent imgComponent) {
        super(initialPosition);
        this.imageComponent = imgComponent;
        
    }

    // Add these setters
    public void setPlayer(PacmanPlayer p) {
        this.player = p;
    }

    public void setObjects(List<PacmanGameObject> objs) {
        this.objects = objs;
    }

    private Vector2 computeDirection(Vector2 playerPos, Vector2 ghostPos, List<PacmanGameObject> objects) {
        // Default implementation - override in subclasses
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
    
    @Override
    public void update() {     
       
       Vector2 currentPos = new Vector2(this.gridComponent.x, this.gridComponent.y);
	   Vector2 player = new Vector2(this.player.gridComponent.x, this.player.gridComponent.y);

	   Vector2 newDir = null;
       
       //Code for computing new direction based on movement behavior
       newDir = computeDirection(player, currentPos, objects);
       //end of code for computing new direction

        //------------------------------------



       // Ghost is asked to move in some direction.
		// But we will only change the actual velocity,
		// if moving one step in the requested direction is allowed.
		// Otherwise, remember kindly the request, but keep going as usual.
		// Also note that collision detection is done in screen space coordinates,
		// hence we need to adjust the velocity accordingly.
		Vector2 adjustedRequestedVelocity = new Vector2(
				newDir.x * PacmanConstants.cellWidth,
				newDir.y * PacmanConstants.cellHeight
		);
		if (CollisionDetection.canPerformTick(
				this, objects, adjustedRequestedVelocity, 
				(obj) -> obj instanceof PacmanObstacle))
        {
            this.velocityComponent.velocity = newDir.copy();
            gridComponent.x += (int)newDir.x;
            gridComponent.y += (int)newDir.y;
            if (gridComponent.x < 0) gridComponent.x = PacmanConstants.gridWidth - 1;
            if (gridComponent.x >= PacmanConstants.gridWidth) gridComponent.x = 0;
            if (gridComponent.y < 0) gridComponent.y = PacmanConstants.gridHeight - 1;
            if (gridComponent.y >= PacmanConstants.gridHeight) gridComponent.y = 0;
            this.snapTransformToGrid();
        }
    }

    @Override
	public void onHit(GameObject other) {
		// No matter what, stop moving in a penetrating direction
		// After making a step and entering into collision, return one step back - and stop moving		
		if (other instanceof PacmanObstacle) {
			velocityComponent.velocity.x *= -1.f;
			velocityComponent.velocity.y *= -1.f;
			this.update();
			velocityComponent.velocity = new Vector2();
        }
    }
        
}