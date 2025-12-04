package Projekat5;

import java.awt.*;
import java.io.File;
import java.util.List;
import javax.swing.JFrame;

public class GameGUI extends JFrame {
	private JTextField nameField, healthField, xField, yField;
    private JComboBox<String> colliderBox;
    private JButton startButton;
    private JTextArea outputArea;
    private Game game;

    public GameGUI() {
        setTitle("Simple Game GUI");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Player Info"));

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Health (0-100):"));
        healthField = new JTextField();
        inputPanel.add(healthField);

        inputPanel.add(new JLabel("X position:"));
        xField = new JTextField();
        inputPanel.add(xField);

        inputPanel.add(new JLabel("Y position:"));
        yField = new JTextField();
        inputPanel.add(yField);

        inputPanel.add(new JLabel("Collider:"));
        colliderBox = new JComboBox<>(new String[]{"Rectangle", "Circle"});
        inputPanel.add(colliderBox);

        add(inputPanel, BorderLayout.NORTH);

       
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Game Log"));
        add(scrollPane, BorderLayout.CENTER);

        
        startButton = new JButton("Start Game");
        add(startButton, BorderLayout.SOUTH);

        startButton.addActionListener(e -> startGame());
    }

    private void startGame() {
        try {
            String name = nameField.getText().strip();
            int health = Integer.parseInt(healthField.getText().strip());
            int x = Integer.parseInt(xField.getText().strip());
            int y = Integer.parseInt(yField.getText().strip());
            String colliderType = (String) colliderBox.getSelectedItem();

            Collidable collider;
            if (colliderType.equalsIgnoreCase("Rectangle")) {
                collider = new RectangleCollider(x, y, 32, 32);
            } else {
                collider = new CircleCollider(x, y, 16);
            }

            Player player = new Player(name, health, x, y, collider);
            game = new Game(player);

            
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select Enemies CSV File");
            int result = fileChooser.showOpenDialog(this);
            if (result != JFileChooser.APPROVE_OPTION) return;

            File csvFile = fileChooser.getSelectedFile();
            List<Enemy> enemies = Game.loadEnemiesFromCSV(csvFile.getAbsolutePath());
            for (Enemy e : enemies) game.addEnemy(e);

            
            game.resolveCollisions();

            
            displayResults();

            
            if (player.getHealth() <= 0) {
                JOptionPane.showMessageDialog(this, player.getName() + " has been defeated!", "Game Over", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, player.getName() + " survived!", "Game Finished", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}