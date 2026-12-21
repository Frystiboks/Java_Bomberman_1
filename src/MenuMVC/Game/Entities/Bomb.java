package MenuMVC.Game.Entities;

import java.util.ArrayList;

import MenuMVC.Game.Animations.Animatable;
import MenuMVC.Game.Animations.AnimationContainer;
import MenuMVC.Game.Animations.CrumblingCrate;
import MenuMVC.Game.Animations.ExplosionAnimation;
import MenuMVC.Game.Board.BoardController;
import MenuMVC.Game.Utilities.Dimension;
import MenuMVC.Game.Utilities.Position;

public class Bomb extends Entity implements TimedEntity{

    private BoardController board;
    private double timeRemaining;
    private int bombSize;
    private boolean activated = false;
    private final Runnable regenerateBomb;

    public Bomb(Position position, BoardController board, Runnable regenerateBomb, int bombSize) {
        super.image = null;
        super.dimension = new Dimension(position, 24, 24);
        this.board = board;
        this.timeRemaining = 5.0;
        this.bombSize = bombSize;
        this.regenerateBomb = regenerateBomb;
    }

    @Override
    public double getTimeRemaining() {
        return timeRemaining;
    }

    @Override
    public void tick(double dt) {
        timeRemaining += -dt;
        System.out.println("Bomb time remaining: " + timeRemaining);
    }

    @Override
    public boolean isExpired() {
        if (timeRemaining <= 0) {
            return true;
        }
        return false;
    }

/**(non-Javadoc)
 * The method activates the bomb and creates explosions in all the cardinal directions
 * it then checks the board if any explosion hits a wall and stops prpopogating the explosion
 * @see MenuMVC.Game.Entities.TimedEntity#activate(java.util.ArrayList, java.util.ArrayList, MenuMVC.Game.Animations.AnimationContainer)
 */
    @Override
    public void activate(ArrayList<Entity> entitiesToRemove, ArrayList<Entity> entitiesToAdd, AnimationContainer<Animatable> animations) {
        // create new explosion and remove the bomb entity
        if (activated) {
            return;
        }
        activated = true;
        entitiesToRemove.add(this);
        regenerateBomb.run();

        Position gridPosition = board.getGridPosition(this);

        int gridX = (int) gridPosition.getX();
        int gridY = (int) gridPosition.getY();

        // Explosion at the bomb's location
        Position position = board.getTilePosition(gridX, gridY);
        Explosion explosion = new Explosion(position);
        entitiesToAdd.add(
            explosion
        );

        animations.add(new ExplosionAnimation(position.getX(), position.getY(), explosion.getDimension().getWidth(), explosion.getDimension().getHeight()));


        // Propagate in all four directions
        createExplosions(entitiesToRemove, entitiesToAdd, gridX, gridY, animations);
    }

    private void createExplosions(ArrayList<Entity> entitiesToRemove,
        ArrayList<Entity> entitiesToAdd,
        int gridX, int gridY,
        AnimationContainer<Animatable> animations) 
        {
        int[][] directions = {
            { 0, -1 }, // Up
            { 0,  1 }, // Down
            {-1,  0 }, // Left
            { 1,  0 }  // Right
        };
        Explosion explosion;
        for (int[] direction : directions) {
            for (int i = 1; i <= bombSize; i++) {
                int x = gridX + direction[0] * i;
                int y = gridY + direction[1] * i;

                // Check board boundaries
                if (x < 0 || x >= board.getGridSize() ||
                    y < 0 || y >= board.getGridSize()) {
                    break;
                }

                Entity obstacle = board.getEntityAt(x, y);

                // Stop if an obstacle blocks the explosion
                if (obstacle instanceof IndestructibleWall) {
                    break;
                }

                Position position = board.getTilePosition(x, y);

                explosion = new Explosion(position);
                entitiesToAdd.add(explosion);
                
                animations.add(new ExplosionAnimation(position.getX(), position.getY(), explosion.getDimension().getWidth(), explosion.getDimension().getHeight()));

                if (obstacle instanceof DestructibleWall) {
                    ((DestructibleWall)obstacle).dropPowerUp(entitiesToAdd, entitiesToRemove);
                    entitiesToRemove.add(obstacle);
                    animations.add(new CrumblingCrate(
                        obstacle.getDimension().getX(),
                        obstacle.getDimension().getY(),
                        obstacle.getDimension().getWidth(),
                        obstacle.getDimension().getHeight()));
                    break;
                }
            }
        }
    }

    @Override
    public Boolean isOccupying(Entity entity) {
        return true;
    }

    @Override
    public void interact(Entity entity) {
        if (entity instanceof Explosion && !activated) {
            //blow up
            activate(board.getEntitiesToRemove(), board.getEntitiesToAdd(), board.getAnimations());
        }
    }
}
