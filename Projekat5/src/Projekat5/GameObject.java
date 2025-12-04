package Projekat5;

public abstract class GameObject {
	private int x, y;
    private Collidable collider;

    public GameObject(int x, int y, Collidable collider) {
        setX(x);
        setY(y);
        if (collider == null) {
            throw new IllegalArgumentException("Collider cannot be null.");
        }
        this.collider = collider;
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public Collidable getCollider() { return collider; }

    
    public boolean intersects(GameObject other) {
        if (other == null) {
            return false; 
        }
        Collidable otherCollider = other.getCollider();
        if (otherCollider == null) {
            return false; 
        }
        return this.collider.intersects(otherCollider);
    }

    
    public abstract String getDisplayName();

    @Override
    public String toString() {
        return getDisplayName() + " at (" + x + "," + y + ")";
    }
}
