import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;

public class SnakesAndLaddersGame extends JFrame {
    private final int BOARD_SIZE = 100;
    private final int BOARD_ROWS = 10;
    private final int BOARD_COLS = 10;
    
    // Data structures without arrays
    private HashMap<Integer, Square> board; 
    private LinkedList<Snake> snakes; 
    private LinkedList<Ladder> ladders; 
    private Queue<Player> playerQueue; 
    private List<Player> players; 
    private List<String> gameLog; 
    
    // GUI Components
    private BoardPanel boardPanel;
    private JPanel controlPanel;
    private JTextArea logArea;
    private JButton rollDiceButton;
    private JButton newGameButton;
    private JLabel currentPlayerLabel;
    private JLabel diceResultLabel;
    private Player[] playerInfoLabels; 
    private JLabel[] playerPositionLabels; 
    
    private Player currentPlayer;
    private Random dice;
    
    public SnakesAndLaddersGame() {
        initializeDataStructures();
        setupGUI();
        setupGame();
    }
    
    private void initializeDataStructures() {
        // Initialize data structures (NO ARRAYS for game logic)
        board = new HashMap<>();
        snakes = new LinkedList<>();
        ladders = new LinkedList<>();
        playerQueue = new LinkedList<>();
        players = new LinkedList<>();
        gameLog = new LinkedList<>();
        dice = new Random();
        
        // Array for display labels only (UI requirement, not game logic)
        playerInfoLabels = new Player[4]; 
        playerPositionLabels = new JLabel[4];
        
        createBoard();
        setupSnakesAndLadders();
    }
    
    private void createBoard() {
        // Create squares using HashMap instead of 2D array
        for (int i = 1; i <= BOARD_SIZE; i++) {
            int row = (i - 1) / BOARD_COLS;
            int col = (i - 1) % BOARD_COLS;
            
            // For snakes and ladders display, alternate row direction
            if (row % 2 == 1) {
                col = BOARD_COLS - 1 - col;
            }
            
            board.put(i, new Square(i, row, col));
        }
    }
    
    private void setupSnakesAndLadders() {
        // Predefined snake and ladder positions
        int[][] snakePositions = {
            {98, 78}, {95, 75}, {93, 73}, {87, 24},
            {62, 19}, {49, 11}, {46, 26}, {16, 6}
        };
        
        int[][] ladderPositions = {
            {4, 14}, {9, 31}, {21, 42}, {28, 84},
            {36, 44}, {51, 67}, {71, 91}, {80, 100}
        };
        
        // Create snake objects
        for (int[] pos : snakePositions) {
            Square start = board.get(pos[0]);
            Square end = board.get(pos[1]);
            snakes.add(new Snake(start, end));
            start.setSnake(new Snake(start, end));
        }
        
        // Create ladder objects
        for (int[] pos : ladderPositions) {
            Square start = board.get(pos[0]);
            Square end = board.get(pos[1]);
            ladders.add(new Ladder(start, end));
            start.setLadder(new Ladder(start, end));
        }
    }
    
    private void setupGUI() {
        setTitle("Snakes and Ladders Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setSize(1200, 800);
        
        // Board Panel (Center)
        boardPanel = new BoardPanel();
        add(boardPanel, BorderLayout.CENTER);
        
        // Control Panel (East)
        controlPanel = createControlPanel();
        add(controlPanel, BorderLayout.EAST);
        
        // Log Area (South)
        logArea = new JTextArea(8, 50);
        logArea.setEditable(false);
        logArea.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        logArea.setBackground(Color.BLACK);
        logArea.setForeground(Color.GREEN);
        logArea.setBorder(new EmptyBorder(5, 5, 5, 5));
        
        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(new TitledBorder("Game Log"));
        add(scrollPane, BorderLayout.SOUTH);
        
        setLocationRelativeTo(null);
    }
    
    private JPanel createControlPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        panel.setPreferredSize(new Dimension(300, 600));
        
        // Current Player Section
        JPanel currentPlayerPanel = new JPanel(new BorderLayout());
        currentPlayerPanel.setBorder(new TitledBorder("Current Player"));
        currentPlayerLabel = new JLabel("Click 'New Game' to start");
        currentPlayerLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        currentPlayerLabel.setHorizontalAlignment(JLabel.CENTER);
        currentPlayerPanel.add(currentPlayerLabel, BorderLayout.CENTER);
        panel.add(currentPlayerPanel);
        panel.add(Box.createVerticalStrut(20));
        
        // Dice Section
        JPanel dicePanel = new JPanel(new BorderLayout());
        dicePanel.setBorder(new TitledBorder("Dice"));
        diceResultLabel = new JLabel("Roll: -");
        diceResultLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        diceResultLabel.setHorizontalAlignment(JLabel.CENTER);
        diceResultLabel.setForeground(Color.RED);
        dicePanel.add(diceResultLabel, BorderLayout.NORTH);
        panel.add(dicePanel);
        panel.add(Box.createVerticalStrut(20));
        
        rollDiceButton = new JButton("Roll Dice");
        rollDiceButton.setEnabled(false);
        rollDiceButton.addActionListener(e -> rollDice());
        rollDiceButton.setPreferredSize(new Dimension(200, 40));
        rollDiceButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        panel.add(rollDiceButton);
        panel.add(Box.createVerticalStrut(20));
        
        // Player Information Section
        JPanel playerInfoPanel = new JPanel();
        playerInfoPanel.setBorder(new TitledBorder("Player Information"));
        playerInfoPanel.setLayout(new BoxLayout(playerInfoPanel, BoxLayout.Y_AXIS));
        panel.add(playerInfoPanel);
        panel.add(Box.createVerticalStrut(20));
        
        // Control Buttons
        newGameButton = new JButton("New Game");
        newGameButton.addActionListener(e -> startNewGame());
        newGameButton.setPreferredSize(new Dimension(150, 40));
        newGameButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 17));
        panel.add(newGameButton);
        
        return panel;
    }
    
    private void setupGame() {
        addLog("WELCOME TO SNAKES AND LADDERS GAME!");
    }
    
    private void startNewGame() {
        // Clear existing game data
        players.clear();
        playerQueue.clear();
        gameLog.clear();
        logArea.setText("");
        
        // Get number of players
        String input = JOptionPane.showInputDialog(this, "Enter number of players (2-4):", "Game Setup", JOptionPane.QUESTION_MESSAGE);
        if (input == null) return;
        
        int numPlayers;
        try {
            numPlayers = Integer.parseInt(input.trim());
            if (numPlayers < 2 || numPlayers > 4) {
                JOptionPane.showMessageDialog(this, "Please enter 2-4 players", "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Create players
        Color[] playerColors = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW};
        for (int i = 0; i < numPlayers; i++) {
            String playerName = JOptionPane.showInputDialog(this, "Enter name for Player " + (i + 1) + ":", "Player Setup", JOptionPane.QUESTION_MESSAGE);
            if (playerName == null || playerName.trim().isEmpty()) {
                playerName = "Player " + (i + 1);
            }
            Player player = new Player(playerName.trim(), playerColors[i]);
            player.setCurrentSquare(board.get(1)); // Start at square 1
            players.add(player);
            playerQueue.offer(player);
        }
        
        // Setup player display
        setupPlayerDisplay();
        
        // Start game
        currentPlayer = playerQueue.peek();
        updateCurrentPlayerDisplay();
        addLog("Game started with " + numPlayers + " players!");
        addLog("Current player: " + currentPlayer.getName());
        
        rollDiceButton.setEnabled(true);
        boardPanel.repaint();
    }
    
    @SuppressWarnings("unused")
    private void setupPlayerDisplay() {
        // Remove existing player info labels
        Container controlContainer = controlPanel.getParent();
        Component[] components = controlPanel.getComponents();
        
        for (Component comp : components) {
            if (comp instanceof JPanel panel) {
                if (panel.getBorder() instanceof TitledBorder && 
                    ((TitledBorder)panel.getBorder()).getTitle().equals("Player Information")) {
                    panel.removeAll();
                    break;
                }
            }
        }
        
        // Add new player info labels
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            playerInfoLabels[i] = player;
            
            JPanel playerPanel = new JPanel(new BorderLayout());
            playerPanel.setBorder(new LineBorder(player.getColor(), 2));
            
            JLabel nameLabel = new JLabel(player.getName());
            nameLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            nameLabel.setHorizontalAlignment(JLabel.CENTER);
            nameLabel.setBackground(player.getColor());
            nameLabel.setOpaque(true);
            playerPanel.add(nameLabel, BorderLayout.NORTH);
            
            playerPositionLabels[i] = new JLabel("Position: 1");
            playerPositionLabels[i].setHorizontalAlignment(JLabel.CENTER);
            playerPanel.add(playerPositionLabels[i], BorderLayout.CENTER);
            
            controlPanel.add(playerPanel);
            controlPanel.add(Box.createVerticalStrut(10));
        }
        
        controlPanel.revalidate();
        controlPanel.repaint();
    }
    
    private void rollDice() {
        if (currentPlayer == null) return;
        
        int diceValue = dice.nextInt(6) + 1;
        diceResultLabel.setText("Roll: " + diceValue);
        
        addLog(currentPlayer.getName() + " rolled a " + diceValue);
        
        // Calculate new position
        int currentPos = currentPlayer.getCurrentSquare().getNumber();
        int newPos = Math.min(currentPos + diceValue, BOARD_SIZE);
        
        if (newPos == BOARD_SIZE) {
            addLog(currentPlayer.getName() + " reached exactly 100!");
        } else if (newPos > BOARD_SIZE) {
            addLog(currentPlayer.getName() + " rolled too high. Needs exactly " + (BOARD_SIZE - currentPos));
            newPos = currentPos; // Stay in current position
        }
        
        if (newPos != currentPos) {
            // Move player
            currentPlayer.setCurrentSquare(board.get(newPos));
            addLog(currentPlayer.getName() + " moved to square " + newPos);
            
            // Check for snakes or ladders
            Square currentSquare = currentPlayer.getCurrentSquare();
            
            if (currentSquare.hasSnake()) {
                int snakeEnd = currentSquare.getSnake().getEnd().getNumber();
                addLog("Oh no! " + currentPlayer.getName() + " hit a snake! Sliding down to square " + snakeEnd);
                currentPlayer.setCurrentSquare(currentSquare.getSnake().getEnd());
            } else if (currentSquare.hasLadder()) {
                int ladderEnd = currentSquare.getLadder().getEnd().getNumber();
                addLog("Great! " + currentPlayer.getName() + " found a ladder! Climbing to square " + ladderEnd);
                currentPlayer.setCurrentSquare(currentSquare.getLadder().getEnd());
            }
        }
        
        // Check for win condition
        if (currentPlayer.getCurrentSquare().getNumber() == BOARD_SIZE) {
            addLog("🎉 " + currentPlayer.getName() + " WINS THE GAME! 🎉");
            rollDiceButton.setEnabled(false);
            JOptionPane.showMessageDialog(this, "CONGRATULATIONS!\n" + currentPlayer.getName() + " wins the game!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        // Update display
        updatePlayerPositionsDisplay();
        boardPanel.repaint();
        
        // Next player's turn
        playerQueue.offer(playerQueue.poll());
        currentPlayer = playerQueue.peek();
        updateCurrentPlayerDisplay();
        addLog("Next turn: " + currentPlayer.getName());
    }
    
    private void updateCurrentPlayerDisplay() {
        currentPlayerLabel.setText(currentPlayer.getName() + "'s Turn");
        currentPlayerLabel.setForeground(currentPlayer.getColor());
    }
    
    private void updatePlayerPositionsDisplay() {
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            int position = player.getCurrentSquare().getNumber();
            playerPositionLabels[i].setText("Position: " + position);
        }
    }
    
    private void addLog(String message) {
        gameLog.add(message);
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
    
    // Inner classes for data structures
    class Square {
        private final int number;
        private final int row;
        private final int col;
        private Snake snake;
        private Ladder ladder;
        
        public Square(int number, int row, int col) {
            this.number = number;
            this.row = row;
            this.col = col;
        }
        
        // Getters
        public int getNumber() { return number; }
        public int getRow() { return row; }
        public int getCol() { return col; }
        public Snake getSnake() { return snake; }
        public Ladder getLadder() { return ladder; }
        
        // Setters
        public void setSnake(Snake snake) { this.snake = snake; }
        public void setLadder(Ladder ladder) { this.ladder = ladder; }
        
        public boolean hasSnake() { return snake != null; }
        public boolean hasLadder() { return ladder != null; }
    }
    
    class Snake {
        private final Square start;
        private final Square end;
        
        public Snake(Square start, Square end) {
            this.start = start;
            this.end = end;
        }
        
        public Square getStart() { return start; }
        public Square getEnd() { return end; }
    }
    
    class Ladder {
        private final Square start;
        private final Square end;
        
        public Ladder(Square start, Square end) {
            this.start = start;
            this.end = end;
        }
        
        public Square getStart() { return start; }
        public Square getEnd() { return end; }
    }
    
    class Player {
        private final String name;
        private final Color color;
        private Square currentSquare;
        
        public Player(String name, Color color) {
            this.name = name;
            this.color = color;
        }
        
        public String getName() { return name; }
        public Color getColor() { return color; }
        public Square getCurrentSquare() { return currentSquare; }
        public void setCurrentSquare(Square square) { this.currentSquare = square; }
    }
    
    // Custom board panel for drawing
    class BoardPanel extends JPanel {
        private static final int CELL_SIZE = 60;
        private static final int PADDING = 20;
        
        public BoardPanel() {
            setBorder(new TitledBorder("Snakes and Ladders Board"));
            setPreferredSize(new Dimension(
                BOARD_COLS * CELL_SIZE + 2 * PADDING,
                BOARD_ROWS * CELL_SIZE + 2 * PADDING
            ));
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            drawBoard(g);
        }
        
        private void drawBoard(Graphics g) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setStroke(new BasicStroke(2));
            
            // Draw grid
            for (int i = 1; i <= BOARD_SIZE; i++) {
                Square square = board.get(i);
                int x = PADDING + square.getCol() * CELL_SIZE;
                int y = PADDING + (BOARD_ROWS - 1 - square.getRow()) * CELL_SIZE;
                
                // Draw square background
                if (square.hasSnake() || square.hasLadder()) {
                    g2d.setColor(Color.YELLOW);
                } else {
                    g2d.setColor(Color.WHITE);
                }
                g2d.fillRect(x, y, CELL_SIZE - 1, CELL_SIZE - 1);
                
                // Draw square border
                g2d.setColor(Color.BLACK);
                g2d.drawRect(x, y, CELL_SIZE - 1, CELL_SIZE - 1);
                
                // Draw square number
                g2d.setColor(Color.BLACK);
                g2d.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
                g2d.drawString(String.valueOf(i), x + 5, y + 20);
                
                // Draw snakes and ladders
                if (square.hasSnake()) {
                    drawSnake(g2d, square, board.get(square.getSnake().getEnd().getNumber()));
                } else if (square.hasLadder()) {
                    drawLadder(g2d, square, board.get(square.getLadder().getEnd().getNumber()));
                }
            }
            
            // Draw player tokens
            drawPlayerTokens(g2d);
        }
        
        private void drawSnake(Graphics2D g2d, Square start, Square end) {
            int startX = PADDING + start.getCol() * CELL_SIZE + CELL_SIZE / 2;
            int startY = PADDING + (BOARD_ROWS - 1 - start.getRow()) * CELL_SIZE + CELL_SIZE / 2;
            int endX = PADDING + end.getCol() * CELL_SIZE + CELL_SIZE / 2;
            int endY = PADDING + (BOARD_ROWS - 1 - end.getRow()) * CELL_SIZE + CELL_SIZE / 2;
            
            g2d.setColor(Color.RED);
            g2d.setStroke(new BasicStroke(3));
            g2d.drawLine(startX, startY, endX, endY);
            
            // Draw snake head
            g2d.fillOval(startX - 5, startY - 5, 10, 10);
        }
        
        /**
         * @param g2d
         * @param start
         * @param end
         */
        private void drawLadder(Graphics2D g2d, Square start, Square end) {
            int startX = PADDING + start.getCol() * CELL_SIZE + CELL_SIZE / 2;
            int startY = PADDING + (BOARD_ROWS - 1 - start.getRow()) * CELL_SIZE + CELL_SIZE / 2;
            int endX = PADDING + end.getCol() * CELL_SIZE + CELL_SIZE / 2;
            int endY = PADDING + (BOARD_ROWS - 1 - end.getRow()) * CELL_SIZE + CELL_SIZE / 2;
            
            g2d.setColor(Color.GREEN);
            g2d.setStroke(new BasicStroke(3));
            g2d.drawLine(startX, startY, endX, endY);
            
            // Draw ladder rungs
            g2d.setStroke(new BasicStroke(2));
            for (int i = 0; i <= 4; i++) {
                int t = (int) (i / 4.0f);
                int x = (int) (startX + t * (endX - startX));
                int y = (int) (startY + t * (endY - startY));
                g2d.drawLine(x - 5, y, x + 5, y);
            }
        }
        
        private void drawPlayerTokens(Graphics2D g2d) {
            for (int i = 0; i < players.size(); i++) {
                Player player = players.get(i);
                if (player.getCurrentSquare() != null) {
                    Square square = player.getCurrentSquare();
                    int x = PADDING + square.getCol() * CELL_SIZE + CELL_SIZE / 2;
                    int y = PADDING + (BOARD_ROWS - 1 - square.getRow()) * CELL_SIZE + CELL_SIZE / 2;
                    
                    // Offset players if multiple on same square
                    int offset = (i - 1) * 8;
                    x += offset;
                    
                    g2d.setColor(player.getColor());
                    g2d.fillOval(x - 8, y - 8, 16, 16);
                    g2d.setColor(Color.BLACK);
                    g2d.setStroke(new BasicStroke(1));
                    g2d.drawOval(x - 8, y - 8, 16, 16);
                }
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakesAndLaddersGame::extracted);
    }

    private static void extracted() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException e) {
        }
        new SnakesAndLaddersGame().setVisible(true);
    }
}