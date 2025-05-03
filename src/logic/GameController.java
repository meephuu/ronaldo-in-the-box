package logic;

public class GameController {
    private GameMap gameMap;
    private Player player;
    private Door door;
    private Stack<MoveState> undoStack;

    public GameController(int level);
    public void handleKeyPress(KeyCode key);
    public void handleDirection(Direction dir);
    public void undo();
    public void restart();
    public void checkDoorCondition();
}
