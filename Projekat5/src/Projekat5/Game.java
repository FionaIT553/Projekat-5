package Projekat5;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
public class Game {
	private Player player;
    private List<Enemy> enemies = new ArrayList<>();
    private List<String> log = new ArrayList<>();

    public Game(Player player) {
        this.player = player;
    }

    public void addEnemy(Enemy e) {
        enemies.add(e);
        log.add("Added enemy: " + e);
    }

    public void decreaseHealth(Player p, Enemy e) {
        int damage = e.getEffectiveDamage();
        int newHealth = Math.max(0, p.getHealth() - damage);
        p.setHealth(newHealth);
        log.add(p.getName() + " takes " + damage + " damage from " + e.getType() + ". New health: " + newHealth);
    }

    public boolean checkCollision(Player p, Enemy e) {
        return p.intersects(e);
    }

    public List<Enemy> findByType(String query) {
        return enemies.stream()
                .filter(e -> e.getType().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Enemy> collidingWithPlayer() {
        return enemies.stream()
                .filter(e -> checkCollision(player, e))
                .collect(Collectors.toList());
    }

    public void resolveCollisions() {
        for (Enemy e : enemies) {
            if (checkCollision(player, e)) {
                decreaseHealth(player, e);
            }
        }
    }

    public List<Enemy> getEnemies() { return enemies; }
    public Player getPlayer() { return player; }
    public List<String> getLog() { return log; }

    public static List<Enemy> loadEnemiesFromCSV(String filePath) throws IOException {
        List<Enemy> enemies = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = br.readLine()) != null) {
            if (line.strip().isEmpty()) continue;
            String[] tokens = line.split(",");
            if (tokens.length < 7) throw new IllegalArgumentException("Invalid CSV format.");

            String type = tokens[0].strip();
            String cls = tokens[1].strip();
            int x = Integer.parseInt(tokens[2].strip());
            int y = Integer.parseInt(tokens[3].strip());
            String shape = tokens[4].strip();
            int attr1 = Integer.parseInt(tokens[5].strip());
            int attr2 = Integer.parseInt(tokens[6].strip());

            Collidable collider;
            if (shape.equalsIgnoreCase("rectangle")) {
                collider = new RectangleCollider(x, y, attr1, attr2);
            } else if (shape.equalsIgnoreCase("circle")) {
                collider = new CircleCollider(x, y, attr1);
            } else {
                throw new IllegalArgumentException("Unknown collider type.");
            }

            Enemy e;
            if (cls.equalsIgnoreCase("melee")) {
                e = new MeleeEnemy(type, attr1, attr2, x, y, collider);
            } else if (cls.equalsIgnoreCase("boss")) {
                e = new BossEnemy(type, attr1, attr2, x, y, collider);
            } else {
                throw new IllegalArgumentException("Unknown enemy class.");
            }

            enemies.add(e);
        }
        br.close();
        return enemies;
    }
}
