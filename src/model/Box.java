package model;

public abstract class Box extends GameObject implements Movable {
    protected OpenDirection openSide;
    protected BoxSize size;
    protected Box containedBox;

    public Box(int x, int y, OpenDirection openSide, BoxSize size);
    public BoxSize getSize();
    public boolean isSmall();
    public boolean isLarge();
    public boolean canBeEnteredFrom(Direction dir);
    public boolean canMoveInDirection(Direction dir);
    public boolean canBeContainedIn(Box other);
    public boolean canContain(Box other);
    public void setContainedBox(Box box);
    public Box getContainedBox();
    public abstract BoxType getBoxType();
}

