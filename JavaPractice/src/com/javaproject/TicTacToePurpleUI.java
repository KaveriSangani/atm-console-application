package com.javaproject;

	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.*;
	import javax.swing.border.EmptyBorder;
	import java.util.ArrayList;
	import java.util.List;
	import javax.swing.Timer;

	/**
	 * TicTacToePurpleUI.java
	 * Modern Purple & White themed Tic-Tac-Toe with scoreboard, hover effects, rounded buttons.
	 *
	 * Put this file in package com.javaproject.gui and run.
	 */
	public class TicTacToePurpleUI extends JFrame {

	    private final RoundedButton[][] buttons = new RoundedButton[3][3];
	    private final char[][] board = new char[3][3]; // 'X', 'O', or ' '
	    private char currentPlayer = 'X';

	    private int xWins = 0;
	    private int oWins = 0;
	    private int draws = 0;

	    // UI elements
	    private final JLabel scoreLabel = new JLabel();
	    private final JLabel turnLabel = new JLabel();

	    // Theme colors
	    private final Color bg = new Color(0x1b0b1f);          // deep purple background
	    private final Color card = new Color(0xF8F7FB);        // white-ish card
	    private final Color primary = new Color(0x7C4DFF);     // purple accent
	    private final Color primaryDark = new Color(0x5a2ae6); // darker purple
	    private final Color xColor = new Color(0x2E2B4F);      // dark text for X
	    private final Color oColor = new Color(0x2E2B4F);      // dark text for O

	    public TicTacToePurpleUI() {
	        initBoardArray();
	        initUI();
	    }

	    private void initBoardArray() {
	        for (int i = 0; i < 3; i++)
	            for (int j = 0; j < 3; j++)
	                board[i][j] = ' ';
	    }

	    private void initUI() {
	        setTitle("Tic-Tac-Toe — Purple & White");
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setSize(520, 640);
	        setLocationRelativeTo(null);
	        setResizable(false);
	        getContentPane().setBackground(bg);
	        setLayout(new BorderLayout());

	        // Top panel (title + score)
	        JPanel top = new JPanel(new BorderLayout());
	        top.setBackground(bg);
	        top.setBorder(new EmptyBorder(18, 18, 8, 18));

	        JLabel title = new JLabel("Tic-Tac-Toe");
	        title.setForeground(card);
	        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
	        top.add(title, BorderLayout.WEST);

	        // Scoreboard & turn
	        JPanel rightTop = new JPanel(new GridLayout(2, 1, 4, 4));
	        rightTop.setOpaque(false);

	        scoreLabel.setForeground(card);
	        scoreLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
	        updateScoreLabel();

	        turnLabel.setForeground(primary);
	        turnLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
	        updateTurnLabel();

	        rightTop.add(scoreLabel);
	        rightTop.add(turnLabel);
	        top.add(rightTop, BorderLayout.EAST);

	        add(top, BorderLayout.NORTH);

	        // Card-like board panel
	        JPanel boardCard = new JPanel(new BorderLayout());
	        boardCard.setBackground(card);
	        boardCard.setBorder(new EmptyBorder(18, 18, 18, 18));
	        boardCard.setPreferredSize(new Dimension(480, 480));
	        boardCard.setMaximumSize(new Dimension(480, 480));

	        // Grid for buttons
	        JPanel grid = new JPanel(new GridLayout(3, 3, 18, 18));
	        grid.setBackground(card);

	        Font btnFont = new Font("Segoe UI", Font.BOLD, 48);

	        for (int r = 0; r < 3; r++) {
	            for (int c = 0; c < 3; c++) {
	                RoundedButton btn = new RoundedButton("");
	                btn.setFont(btnFont);
	                btn.setPreferredSize(new Dimension(140, 140));
	                btn.setBackground(primary);
	                btn.setForeground(card);
	                btn.setFocusPainted(false);
	                btn.setOpaque(false); // painted in RoundedButton
	                int rr = r, cc = c;

	                // Hover effect
	                btn.addMouseListener(new MouseAdapter() {
	                    @Override
	                    public void mouseEntered(MouseEvent e) {
	                        if (board[rr][cc] == ' ')
	                            btn.setHover(true);
	                    }

	                    @Override
	                    public void mouseExited(MouseEvent e) {
	                        btn.setHover(false);
	                    }
	                });

	                btn.addActionListener(e -> handleMove(rr, cc, btn));
	                buttons[r][c] = btn;
	                grid.add(btn);
	            }
	        }

	        boardCard.add(grid, BorderLayout.CENTER);

	        // Controls below board: Restart & Exit
	        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 10));
	        controls.setBackground(card);

	        // Restart button
	        RoundedButton restart = new RoundedButton("Restart");
	        restart.setPreferredSize(new Dimension(140, 44));
	        restart.setFont(new Font("Segoe UI", Font.BOLD, 14));
	        restart.setBackground(primaryDark);
	        restart.setForeground(card);
	        restart.addActionListener(e -> resetGame());
	        controls.add(restart);

	        // Exit button
	        RoundedButton exit = new RoundedButton("Exit");
	        exit.setPreferredSize(new Dimension(140, 44));
	        exit.setFont(new Font("Segoe UI", Font.BOLD, 14));
	        exit.setBackground(new Color(0xE76F51));
	        exit.setForeground(card);
	        exit.addActionListener(e -> System.exit(0));
	        controls.add(exit);

	        boardCard.add(controls, BorderLayout.SOUTH);

	        // Put boardCard centered with some padding
	        JPanel centerWrap = new JPanel();
	        centerWrap.setBackground(bg);
	        centerWrap.setBorder(new EmptyBorder(10, 10, 18, 10));
	        centerWrap.add(boardCard);

	        add(centerWrap, BorderLayout.CENTER);

	        setVisible(true);
	    }

	    private void handleMove(int r, int c, RoundedButton b) {
	        if (board[r][c] != ' ') {
	            // invalid
	            Toolkit.getDefaultToolkit().beep();
	            return;
	        }

	        board[r][c] = currentPlayer;
	        b.setText(String.valueOf(currentPlayer));
	        b.setForeground(currentPlayer == 'X' ? xColor : oColor);
	        b.setBackground(card); // make placed moves white background with purple text for contrast
	        b.setPlaced(true);

	        // Check winner
	        List<Point> winLine = getWinningLineIfAny();
	        if (!winLine.isEmpty()) {
	            // highlight and update score
	            highlightWinningLine(winLine);
	            if (currentPlayer == 'X') xWins++; else oWins++;
	            updateScoreLabel();
	            updateTurnLabelToWinner();
	            // Reset after a short delay to show highlight
	            Timer t = new Timer(1200, evt -> {
	                resetBoardOnly();
	            });
	            t.setRepeats(false);
	            t.start();
	            return;
	        }

	        // Check draw
	        if (isDraw()) {
	            draws++;
	            updateScoreLabel();
	            JOptionPane.showMessageDialog(this, "It's a draw!", "Draw", JOptionPane.INFORMATION_MESSAGE);
	            resetBoardOnly();
	            return;
	        }

	        // Switch player
	        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
	        updateTurnLabel();
	    }

	    // Update score label text
	    private void updateScoreLabel() {
	        String s = String.format("X : %d    |    O : %d    |    Draws : %d", xWins, oWins, draws);
	        scoreLabel.setText(s);
	    }

	    private void updateTurnLabel() {
	        turnLabel.setText("Turn: " + currentPlayer);
	        turnLabel.setForeground(primary);
	    }

	    private void updateTurnLabelToWinner() {
	        turnLabel.setText(currentPlayer + " Wins!");
	        turnLabel.setForeground(new Color(0x0B6623)); // green-ish for winner
	    }

	    private boolean isDraw() {
	        for (int i = 0; i < 3; i++)
	            for (int j = 0; j < 3; j++)
	                if (board[i][j] == ' ')
	                    return false;
	        return true;
	    }

	    // Return list of Points forming winning line if present, else empty list
	    private List<Point> getWinningLineIfAny() {
	        List<Point> line = new ArrayList<>();

	        // rows
	        for (int r = 0; r < 3; r++) {
	            if (board[r][0] == currentPlayer &&
	                board[r][1] == currentPlayer &&
	                board[r][2] == currentPlayer) {
	                line.add(new Point(r, 0));
	                line.add(new Point(r, 1));
	                line.add(new Point(r, 2));
	                return line;
	            }
	        }

	        // cols
	        for (int c = 0; c < 3; c++) {
	            if (board[0][c] == currentPlayer &&
	                board[1][c] == currentPlayer &&
	                board[2][c] == currentPlayer) {
	                line.add(new Point(0, c));
	                line.add(new Point(1, c));
	                line.add(new Point(2, c));
	                return line;
	            }
	        }

	        // diag
	        if (board[0][0] == currentPlayer &&
	            board[1][1] == currentPlayer &&
	            board[2][2] == currentPlayer) {
	            line.add(new Point(0, 0));
	            line.add(new Point(1, 1));
	            line.add(new Point(2, 2));
	            return line;
	        }

	        if (board[0][2] == currentPlayer &&
	            board[1][1] == currentPlayer &&
	            board[2][0] == currentPlayer) {
	            line.add(new Point(0, 2));
	            line.add(new Point(1, 1));
	            line.add(new Point(2, 0));
	            return line;
	        }

	        return line;
	    }

	    // Highlight the winning buttons with a quick animated blink
	    private void highlightWinningLine(List<Point> line) {
	        Timer animator = new Timer(180, null);
	        final int[] step = {0};
	        animator.addActionListener(e -> {
	            boolean on = (step[0] % 2 == 0);
	            for (Point p : line) {
	                RoundedButton btn = buttons[p.x][p.y];
	                btn.setBackground(on ? primary : new Color(0xFFD6FF)); // alternate purple / pale
	                btn.setForeground(on ? card : (currentPlayer == 'X' ? xColor : oColor));
	            }
	            step[0]++;
	            if (step[0] >= 6) {
	                ((Timer) e.getSource()).stop();
	            }
	        });
	        animator.start();
	    }

	    // Reset board but keep scores
	    private void resetBoardOnly() {
	        initBoardArray();
	        currentPlayer = 'X';
	        for (int r = 0; r < 3; r++) {
	            for (int c = 0; c < 3; c++) {
	                RoundedButton btn = buttons[r][c];
	                btn.setText("");
	                btn.setPlaced(false);
	                btn.setBackground(primary);
	                btn.setForeground(card);
	            }
	        }
	        updateTurnLabel();
	    }

	    // Reset everything including scores
	    private void resetGame() {
	        xWins = 0;
	        oWins = 0;
	        draws = 0;
	        updateScoreLabel();
	        resetBoardOnly();
	    }

	    // RoundedButton: paints rounded background and supports hover state & placed state
	    private class RoundedButton extends JButton {
	        private boolean hover = false;
	        private boolean placed = false;

	        RoundedButton(String text) {
	            super(text);
	            setContentAreaFilled(false);
	            setBorderPainted(false);
	            setFocusPainted(false);
	        }

	        void setHover(boolean h) {
	            hover = h;
	            repaint();
	        }

	        void setPlaced(boolean p) {
	            placed = p;
	            repaint();
	        }

	        @Override
	        protected void paintComponent(Graphics g) {
	            Graphics2D g2 = (Graphics2D) g.create();
	            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

	            int width = getWidth();
	            int height = getHeight();
	            int arc = Math.min(width, height) / 4;

	            // Choose background based on state
	            Color fill;
	            if (placed) {
	                fill = card; // placed moves use white card background
	            } else {
	                if (hover) {
	                    // slightly lighter purple when hovered
	                    fill = primary.darker().brighter();
	                } else {
	                    fill = primary;
	                }
	            }

	            // Draw shadow/soft border
	            g2.setColor(fill);
	            g2.fillRoundRect(0, 0, width, height, arc, arc);

	            // Inner subtle border
	            g2.setColor(fill.darker());
	            g2.drawRoundRect(0, 0, width - 1, height - 1, arc, arc);

	            // Draw the text centered
	            FontMetrics fm = g2.getFontMetrics();
	            String txt = getText();
	            if (txt != null && !txt.isEmpty()) {
	                int strWidth = fm.stringWidth(txt);
	                int strHeight = fm.getAscent();
	                // choose text color
	                Color textColor = getForeground();
	                g2.setColor(textColor);
	                g2.setFont(getFont());
	                g2.drawString(txt, (width - strWidth) / 2, (height + strHeight) / 2 - 6);
	            }

	            g2.dispose();
	        }
	    }

	    // Entry point - ensure GUI is created on EDT
	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> {
	            new TicTacToePurpleUI();
	        });
	    }
	}


