//package com.mycompany.java1;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.*;
//import java.awt.image.BufferedImage;
//import java.io.*;
//import javax.imageio.ImageIO;
//
//public class Java1 extends JFrame {
//    private BufferedImage canvasImage;
//    private Graphics2D g2d;
//    private Color currentColor = Color.BLACK;
//    private int brushSize = 5;
//    private JButton colorButton, clearButton, undoButton, saveButton;
//    private JComboBox<Integer> brushSizeComboBox;
//    private java.util.Stack<BufferedImage> undoStack = new java.util.Stack<>();
//    private DrawingPanel drawingPanel;
//
//    public Java1() {
//        setTitle("Simple Paint Application");
//        setSize(800, 600);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//        // Set the overall frame background color
//        getContentPane().setBackground(new Color(240, 240, 240));
//
//        // Create a top panel for buttons with a beautiful layout
//        JPanel controlPanel = new JPanel();
//        controlPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
//        controlPanel.setBackground(new Color(50, 50, 50));
//
//       // Color Picker Button with custom icon and hover effect
//colorButton = new JButton("Choose Color");
//colorButton.setFont(new Font("Arial", Font.BOLD, 12));
//colorButton.setBackground(new Color(100, 149, 237));
//colorButton.setForeground(Color.WHITE);
//colorButton.setFocusPainted(false);
//colorButton.setPreferredSize(new Dimension(120, 40));
//colorButton.setBorder(BorderFactory.createLineBorder(new Color(100, 149, 237), 2, true)); // Rounded corners
//colorButton.addActionListener(e -> {
//    Color color = JColorChooser.showDialog(this, "Choose a Color", currentColor);
//    if (color != null) {
//        currentColor = color;
//    }
//});
//colorButton.addMouseListener(new java.awt.event.MouseAdapter() {
//    public void mouseEntered(java.awt.event.MouseEvent evt) {
//        colorButton.setBackground(new Color(70, 130, 180)); // Change color on hover
//    }
//    public void mouseExited(java.awt.event.MouseEvent evt) {
//        colorButton.setBackground(new Color(100, 149, 237));
//    }
//});
//
//// Clear Button with a custom design and hover effect
//clearButton = new JButton("Clear");
//clearButton.setFont(new Font("Arial", Font.BOLD, 12));
//clearButton.setBackground(new Color(255, 69, 0));
//clearButton.setForeground(Color.WHITE);
//clearButton.setFocusPainted(false);
//clearButton.setPreferredSize(new Dimension(120, 40));
//clearButton.setBorder(BorderFactory.createLineBorder(new Color(255, 69, 0), 2, true)); // Rounded corners
//clearButton.addActionListener(e -> drawingPanel.clearCanvas());
//clearButton.addMouseListener(new java.awt.event.MouseAdapter() {
//    public void mouseEntered(java.awt.event.MouseEvent evt) {
//        clearButton.setBackground(new Color(255, 99, 71)); // Change color on hover
//    }
//    public void mouseExited(java.awt.event.MouseEvent evt) {
//        clearButton.setBackground(new Color(255, 69, 0));
//    }
//});
//
//// Undo Button with a custom design and hover effect
//undoButton = new JButton("Undo");
//undoButton.setFont(new Font("Arial", Font.BOLD, 12));
//undoButton.setBackground(new Color(60, 179, 113));
//undoButton.setForeground(Color.WHITE);
//undoButton.setFocusPainted(false);
//undoButton.setPreferredSize(new Dimension(120, 40));
//undoButton.setBorder(BorderFactory.createLineBorder(new Color(60, 179, 113), 2, true)); // Rounded corners
//undoButton.addActionListener(e -> drawingPanel.undo());
//undoButton.addMouseListener(new java.awt.event.MouseAdapter() {
//    public void mouseEntered(java.awt.event.MouseEvent evt) {
//        undoButton.setBackground(new Color(34, 139, 34)); // Change color on hover
//    }
//    public void mouseExited(java.awt.event.MouseEvent evt) {
//        undoButton.setBackground(new Color(60, 179, 113));
//    }
//});
//
//// Save Button with a custom design and hover effect
//saveButton = new JButton("Save Image");
//saveButton.setFont(new Font("Arial", Font.BOLD, 12));
//saveButton.setBackground(new Color(255, 215, 0));
//saveButton.setForeground(Color.WHITE);
//saveButton.setFocusPainted(false);
//saveButton.setPreferredSize(new Dimension(120, 40));
//saveButton.setBorder(BorderFactory.createLineBorder(new Color(255, 215, 0), 2, true)); // Rounded corners
//saveButton.addActionListener(e -> saveImage());
//saveButton.addMouseListener(new java.awt.event.MouseAdapter() {
//    public void mouseEntered(java.awt.event.MouseEvent evt) {
//        saveButton.setBackground(new Color(255, 223, 0)); // Change color on hover
//    }
//    public void mouseExited(java.awt.event.MouseEvent evt) {
//        saveButton.setBackground(new Color(255, 215, 0));
//    }
//});
//
//        // Brush Size Selector with a cleaner UI
//        Integer[] brushSizes = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        brushSizeComboBox = new JComboBox<>(brushSizes);
//        brushSizeComboBox.setFont(new Font("Arial", Font.PLAIN, 12));
//        brushSizeComboBox.setPreferredSize(new Dimension(80, 30));
//        brushSizeComboBox.setBackground(Color.WHITE);
//        brushSizeComboBox.addActionListener(e -> brushSize = (int) brushSizeComboBox.getSelectedItem());
//
//        // Clear Button with a custom design and hover effect
//        clearButton = new JButton("Clear");
//        clearButton.setFont(new Font("Arial", Font.BOLD, 12));
//        clearButton.setBackground(new Color(255, 69, 0));
//        clearButton.setForeground(Color.WHITE);
//        clearButton.setFocusPainted(false);
//        clearButton.setPreferredSize(new Dimension(120, 40));
//        clearButton.addActionListener(e -> drawingPanel.clearCanvas());
//        clearButton.addMouseListener(new java.awt.event.MouseAdapter() {
//            public void mouseEntered(java.awt.event.MouseEvent evt) {
//                clearButton.setBackground(new Color(255, 99, 71)); // Change color on hover
//            }
//            public void mouseExited(java.awt.event.MouseEvent evt) {
//                clearButton.setBackground(new Color(255, 69, 0));
//            }
//        });
//
//        // Undo Button with a custom design and hover effect
//        undoButton = new JButton("Undo");
//        undoButton.setFont(new Font("Arial", Font.BOLD, 12));
//        undoButton.setBackground(new Color(60, 179, 113));
//        undoButton.setForeground(Color.WHITE);
//        undoButton.setFocusPainted(false);
//        undoButton.setPreferredSize(new Dimension(120, 40));
//        undoButton.addActionListener(e -> drawingPanel.undo());
//        undoButton.addMouseListener(new java.awt.event.MouseAdapter() {
//            public void mouseEntered(java.awt.event.MouseEvent evt) {
//                undoButton.setBackground(new Color(34, 139, 34)); // Change color on hover
//            }
//            public void mouseExited(java.awt.event.MouseEvent evt) {
//                undoButton.setBackground(new Color(60, 179, 113));
//            }
//        });
//
//        // Save Button with a custom design and hover effect
//        saveButton = new JButton("Save Image");
//        saveButton.setFont(new Font("Arial", Font.BOLD, 12));
//        saveButton.setBackground(new Color(255, 215, 0));
//        saveButton.setForeground(Color.WHITE);
//        saveButton.setFocusPainted(false);
//        saveButton.setPreferredSize(new Dimension(120, 40));
//        saveButton.addActionListener(e -> saveImage());
//        saveButton.addMouseListener(new java.awt.event.MouseAdapter() {
//            public void mouseEntered(java.awt.event.MouseEvent evt) {
//                saveButton.setBackground(new Color(255, 223, 0)); // Change color on hover
//            }
//            public void mouseExited(java.awt.event.MouseEvent evt) {
//                saveButton.setBackground(new Color(255, 215, 0));
//            }
//        });
//
//        // Add components to control panel
//        controlPanel.add(colorButton);
//        controlPanel.add(new JLabel("Brush Size:"));
//        controlPanel.add(brushSizeComboBox);
//        controlPanel.add(clearButton);
//        controlPanel.add(undoButton);
//        controlPanel.add(saveButton);
//
//        // Create drawing panel
//        drawingPanel = new DrawingPanel();
//
//        // Layout the main frame
//        setLayout(new BorderLayout());
//        add(controlPanel, BorderLayout.NORTH);
//        add(drawingPanel, BorderLayout.CENTER);
//    }
//
//    // Inner class for drawing panel
//    private class DrawingPanel extends JPanel {
//        private int prevX, prevY;
//
//        public DrawingPanel() {
//            setBackground(new Color(255, 255, 255)); // Set canvas background to white
//
//            // Mouse listeners for drawing
//            addMouseListener(new MouseAdapter() {
//                public void mousePressed(MouseEvent e) {
//                    // Save current state before drawing
//                    undoStack.push(copyImage(canvasImage));
//                    prevX = e.getX();
//                    prevY = e.getY();
//                }
//            });
//
//            addMouseMotionListener(new MouseAdapter() {
//                public void mouseDragged(MouseEvent e) {
//                    int x = e.getX();
//                    int y = e.getY();
//
//                    // Draw on the canvas
//                    Graphics2D g = canvasImage.createGraphics();
//                    g.setColor(currentColor);
//                    g.setStroke(new BasicStroke(brushSize));
//                    g.drawLine(prevX, prevY, x, y);
//                    g.dispose();
//
//                    prevX = x;
//                    prevY = y;
//
//                    // Repaint the panel
//                    repaint();
//                }
//            });
//
//            // Initialize canvas
//            initCanvas();
//        }
//
//        private void initCanvas() {
//            canvasImage = new BufferedImage(800, 600, BufferedImage.TYPE_INT_ARGB);
//            Graphics2D g = canvasImage.createGraphics();
//            g.setColor(Color.WHITE);
//            g.fillRect(0, 0, getWidth(), getHeight());
//            g.dispose();
//        }
//
//        public void clearCanvas() {
//            // Save current state before clearing
//            undoStack.push(copyImage(canvasImage));
//
//            Graphics2D g = canvasImage.createGraphics();
//            g.setColor(Color.WHITE);
//            g.fillRect(0, 0, getWidth(), getHeight());
//            g.dispose();
//
//            repaint();
//        }
//
//        public void undo() {
//            if (!undoStack.isEmpty()) {
//                canvasImage = undoStack.pop();
//                repaint();
//            }
//        }
//
//        @Override
//        protected void paintComponent(Graphics g) {
//            super.paintComponent(g);
//            g.drawImage(canvasImage, 0, 0, null);
//        }
//    }
//
//    private BufferedImage copyImage(BufferedImage original) {
//        BufferedImage copy = new BufferedImage(
//            original.getWidth(),
//            original.getHeight(),
//            BufferedImage.TYPE_INT_ARGB
//        );
//        Graphics2D g = copy.createGraphics();
//        g.drawImage(original, 0, 0, null);
//        g.dispose();
//        return copy;
//    }
//
//    private void saveImage() {
//        JFileChooser fileChooser = new JFileChooser();
//        fileChooser.setDialogTitle("Save Drawing");
//
//        int userSelection = fileChooser.showSaveDialog(this);
//
//        if (userSelection == JFileChooser.APPROVE_OPTION) {
//            File fileToSave = fileChooser.getSelectedFile();
//            try {
//                if (!fileToSave.getName().toLowerCase().endsWith(".png")) {
//                    fileToSave = new File(fileToSave.getAbsolutePath() + ".png");
//                }
//
//                ImageIO.write(canvasImage, "png", fileToSave);
//                JOptionPane.showMessageDialog(this, "Image saved successfully!");
//            } catch (IOException ex) {
//                JOptionPane.showMessageDialog(this, "Error saving image: " + ex.getMessage());
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> {
//            new Java1().setVisible(true);
//        });
//    }
//}
