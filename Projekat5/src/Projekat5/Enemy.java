package Projekat5;

public abstract class Enemy extends GameObject implements Attacker{
	private String type;
    private int damage;
    private int health;

    public Enemy(String type, int damage, int health, int x, int y, Collidable collider) {
        super(x, y, collider);
        setType(type);
        setDamage(damage);
        setHealth(health);
    }

    public void setType(String type) {
        if (type == null || type.strip().isEmpty()) throw new IllegalArgumentException("Enemy type invalid.");
        this.type = type;
    }

    public String getType() { return type; }

    public void setDamage(int damage) {
        if (damage < 0 || damage > 100) throw new IllegalArgumentException("Damage must be 0-100.");
        this.damage = damage;
    }

    public int getDamage() { return damage; }

    public void setHealth(int health) {
        if (health < 0 || health > 100) throw new IllegalArgumentException("Health must be 0-100.");
        this.health = health;
    }

    public int getHealth() { return health; }

    public int getEffectiveDamage() { return damage; }

    @Override
    public String toString() {
        return "Enemy " + type + " [Damage=" + damage + ", Health=" + health + ", Position=(" + getX() + "," + getY() + ")]";
    }
    @Override
	public String getDisplayName() {
		// TODO Auto-generated method stub
		return null;
	}
	

}
