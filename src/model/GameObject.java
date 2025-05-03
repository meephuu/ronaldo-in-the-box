package model;

public abstract class GameObject extends StackPane {
    protected int x, y;

    public GameObject(int x, int y);
    public int getX();
    public int getY();
    public void setPosition(int x, int y);
    public abstract boolean isSolid();
}
