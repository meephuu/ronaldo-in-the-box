package model;

public class Player extends GameObject {
    private Deque<Box> containmentStack;

    public Player(int x, int y);
    public void move(Direction dir);
    public void enterBox(Box box);
    public void exitBox();
    public Box getCurrentBox();
    public boolean isAttached();
    public boolean isSolid();
}
