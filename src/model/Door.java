package model;

public class Door extends GameObject {
    private boolean open;

    public Door(int x, int y);
    public void open();
    public void close();
    public boolean isOpen();
    public boolean isSolid();
}

