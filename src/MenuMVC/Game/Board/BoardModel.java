package MenuMVC.Game.Board;

import java.util.ArrayList;

import MenuMVC.Game.Animations.Animatable;
import MenuMVC.Game.Animations.AnimationContainer;
import MenuMVC.Game.Entities.Entity;

public class BoardModel {
    public final int GRID_SIZE = 16;
    public final int TILE_SIZE = 32;
    public final int BOARD_SIZE = GRID_SIZE * TILE_SIZE;
    private Entity[][] boardEntities = new Entity[GRID_SIZE][GRID_SIZE]; 
    public ArrayList<Entity> entitiesToRemove;
    public ArrayList<Entity> entitiesToAdd;
    public AnimationContainer<Animatable> animations;

    public BoardModel(ArrayList<Entity> entitiesToRemove, ArrayList<Entity> entitiesToAdd, AnimationContainer<Animatable> animations){
        this.entitiesToAdd = entitiesToAdd;
        this.entitiesToRemove = entitiesToRemove;
        this.animations = animations;
    }

    public Entity[][] getBoardEntities() {
        return boardEntities;
    }

    public int getGRID_SIZE() {
        return GRID_SIZE;
    }

    public int getTILE_SIZE() {
        return TILE_SIZE;
    }
}
