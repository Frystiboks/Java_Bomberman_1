package MenuMVC.Game;

import java.util.ArrayList;

import MenuMVC.Game.Animations.Animatable;
import MenuMVC.Game.Animations.AnimationContainer;
import MenuMVC.Game.Board.BoardController;
import MenuMVC.Game.Board.BoardGenerator;
import MenuMVC.Game.Entities.Entity;
import MenuMVC.Game.Entities.Player;
import MenuMVC.Game.Entities.TimedEntity;
import javafx.scene.image.Image;

public class GameModel {
    
    public BoardController board;
    private BoardGenerator boardGenerator;

    public static Image wall = new Image("MenuMVC/Game/Canvas/assets/terrain/wall.png");
    
    // player 1 images
    //public static Image player1 = new Image("MenuMVC/Game/Canvas/assets/players/blue_down_0.png");
    public static Image[] player1Down = {
        new Image("MenuMVC/Game/Canvas/assets/players/blue_down_0.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_down_1.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_down_2.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_down_3.png"),
    };
    public static Image[] player1Left = {

        new Image("MenuMVC/Game/Canvas/assets/players/blue_left_0.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_left_1.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_left_2.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_left_3.png"),
    };
    public static Image[] player1Right = {
        new Image("MenuMVC/Game/Canvas/assets/players/blue_right_0.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_right_1.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_right_2.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_right_3.png"),
    };
    public static Image[] player1Up = {
        new Image("MenuMVC/Game/Canvas/assets/players/blue_up_0.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_up_1.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_up_2.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/blue_up_3.png"),
    };

    // player 2
    public static Image[] player2Down = {
        new Image("MenuMVC/Game/Canvas/assets/players/red_down_0.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_down_1.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_down_2.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_down_3.png"),
    };
    public static Image[] player2Left = {

        new Image("MenuMVC/Game/Canvas/assets/players/red_left_0.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_left_1.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_left_2.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_left_3.png"),
    };
    public static Image[] player2Right = {
        new Image("MenuMVC/Game/Canvas/assets/players/red_right_0.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_right_1.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_right_2.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_right_3.png"),
    };
    public static Image[] player2Up = {
        new Image("MenuMVC/Game/Canvas/assets/players/red_up_0.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_up_1.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_up_2.png"),
        new Image("MenuMVC/Game/Canvas/assets/players/red_up_3.png"),
    };

    //public static Image player2 = new Image("MenuMVC/Game/Canvas/assets/players/blue_down_0.png");
    public static Image grass = new Image("MenuMVC/Game/Canvas/assets/terrain/grass.png");
    public static Image crate = new Image("MenuMVC/Game/Canvas/assets/terrain/crate.png");


    public static Image[] bomb = {
        new Image("MenuMVC\\Game\\Canvas\\assets\\bombs\\bomb_0.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\bombs\\bomb_1.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\bombs\\bomb_2.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\bombs\\bomb_3.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\bombs\\bomb_4.png"),
    };

    public static Image[] explosion = {
        new Image("MenuMVC\\Game\\Canvas\\assets\\explosions\\explosion_0.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\explosions\\explosion_1.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\explosions\\explosion_2.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\explosions\\explosion_3.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\explosions\\explosion_4.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\explosions\\explosion_5.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\explosions\\explosion_6.png"),
    };

    public static Image[] crumblingCrate = {
        new Image("MenuMVC\\Game\\Canvas\\assets\\crate_break\\crate_break_00.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\crate_break\\crate_break_01.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\crate_break\\crate_break_02.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\crate_break\\crate_break_03.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\crate_break\\crate_break_04.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\crate_break\\crate_break_05.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\crate_break\\crate_break_06.png"),
        new Image("MenuMVC\\Game\\Canvas\\assets\\crate_break\\crate_break_07.png"),
    };

    public static Image capacity = new Image("MenuMVC\\Game\\Canvas\\assets\\powerups\\capacity.png");
    public static Image life = new Image("MenuMVC\\Game\\Canvas\\assets\\powerups\\health.png");
    public static Image range = new Image("MenuMVC\\Game\\Canvas\\assets\\powerups\\range.png");
    public static Image speed = new Image("MenuMVC\\Game\\Canvas\\assets\\powerups\\speed.png");

    private ArrayList<Entity> entitiesToAdd = new ArrayList<>();
    private ArrayList<Entity> entitiesToRemove = new ArrayList<>();
    public ArrayList<Entity> entities = new ArrayList<>();
    private ArrayList<TimedEntity> timedEntities = new ArrayList<>();
    private AnimationContainer<Animatable> animations = new AnimationContainer<>();

    private ArrayList<Player> players = new ArrayList<>();

    public int arenaType = 0;

    public GameModel(int arenaType){
        this.arenaType = arenaType;
        this.board = new BoardController(entitiesToRemove, entitiesToAdd, animations);

        boardGenerator = new BoardGenerator(this.board, arenaType);
        boardGenerator.generate(entities, players);

        players.add(new Player(boardGenerator.getPlayer1SpawnPosition(), "player1", board, 0));
        players.add(new Player(boardGenerator.getPlayer2SpawnPosition(), "player2", board, 1));

        for (Entity player : players) {
            entities.add(player);
        }
    }

    public ArrayList<Entity> getEntitiesToAdd() {
        return entitiesToAdd;
    }

    public ArrayList<Entity> getEntitiesToRemove() {
        return entitiesToRemove;
    }

    public ArrayList<TimedEntity> getTimedEntities() {
        return timedEntities;
    }

    public AnimationContainer<Animatable> getAnimations(){
        return animations;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }
}
