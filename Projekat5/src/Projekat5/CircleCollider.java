package Projekat5;

public class CircleCollider implements Collidable {
    private int centerX, centerY, radius;

    public CircleCollider(int centerX, int centerY, int radius) {
        if (radius <= 0) throw new IllegalArgumentException("Radius must be positive.");
        this.centerX = centerX;
        this.centerY = centerY;
        this.radius = radius;
    }

    public int getCenterX() { return centerX; }
    public int getCenterY() { return centerY; }
    public int getRadius() { return radius; }

    public boolean intersects(Collidable other) {
        if (other instanceof CircleCollider) {
            CircleCollider c = (CircleCollider) other;
            int dx = centerX - c.centerX;
            int dy = centerY - c.centerY;
            int rSum = radius + c.radius;
            return dx * dx + dy * dy <= rSum * rSum;
        } else if (other instanceof RectangleCollider) {
            RectangleCollider r = (RectangleCollider) other;
            int closestX = clamp(centerX, r.getX(), r.getX() + r.getWidth());
            int closestY = clamp(centerY, r.getY(), r.getY() + r.getHeight());
            int dx = centerX - closestX;
            int dy = centerY - closestY;
            return dx * dx + dy * dy <= radius * radius;
        }
        return false;
    }

    private int clamp(int val, int min, int max) {
        return Math.max(min, Math.min(max, val));
    }

	
	public boolean intersects1(Collidable collider) {
		// TODO Auto-generated method stub
		return false;
	}
}
