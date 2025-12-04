package Projekat5;

public class RectangleCollider implements Collidable {
	
	    private int x, y, width, height;

	    public RectangleCollider(int x, int y, int width, int height) {
	        if (width <= 0 || height <= 0)
	            throw new IllegalArgumentException("Width and height must be positive.");
	        this.x = x;
	        this.y = y;
	        this.width = width;
	        this.height = height;
	    }

	    public int getX() { return x; }
	    public int getY() { return y; }
	    public int getWidth() { return width; }
	    public int getHeight() { return height; }

	
	    public boolean intersects(Collidable other) {
	        if (other instanceof RectangleCollider) {
	            RectangleCollider r = (RectangleCollider) other;
	            return x < r.x + r.width && x + width > r.x &&
	                   y < r.y + r.height && y + height > r.y;
	        } else if (other instanceof CircleCollider) {
	            CircleCollider c = (CircleCollider) other;
	            int closestX = clamp(c.getCenterX(), x, x + width);
	            int closestY = clamp(c.getCenterY(), y, y + height);
	            int dx = c.getCenterX() - closestX;
	            int dy = c.getCenterY() - closestY;
	            return dx * dx + dy * dy <= c.getRadius() * c.getRadius();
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
