package logic;

public class GameMap {
    private List<GameObject> allObjects;
    private GridPane gridPane;

    public void loadLevel(List<Tile> tiles);
    public void addObject(GameObject obj);
    public void removeObject(GameObject obj);
    public List<GameObject> getObjectsAt(int x, int y);
    public Optional<GameObject> getTopObjectAt(int x, int y, Class<?> type);
}
