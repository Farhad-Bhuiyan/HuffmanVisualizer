package com.mycompany.huffmanvisualizer;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.Line2D;
import java.util.*;

public class HuffmanVisualizer extends JFrame {

    private JTextArea inputArea, codeArea;
    private JTable freqTable;
    private TreePanel treePanel;

    String encodedText = "";
    String currentDecode = "";
    int decodeIndex = 0;
    Node decodeNode = null;
    Map<Character, String> lastCodes = new HashMap<>();

    // 🎨 Color Theme
    Color bg = new Color(245, 247, 250);
    Color primary = new Color(72, 133, 237);
    Color secondary = new Color(66, 184, 131);
    Color accent = new Color(255, 193, 7);
    Color panelColor = Color.WHITE;

    class Node implements Comparable<Node> {
        char ch;
        int freq;
        Node left, right;

        Node(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }

        Node(int freq, Node l, Node r) {
            this.freq = freq;
            left = l;
            right = r;
        }

        public boolean isLeaf() {
            return left == null && right == null;
        }

        public int compareTo(Node o) {
            return this.freq - o.freq;
        }
    }

    public HuffmanVisualizer() {

        setTitle("✨ Huffman Coding Visualizer");
        setSize(1100, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(bg);

        // ===== TOP PANEL =====
        JPanel topPanel = new JPanel();
        topPanel.setBackground(panelColor);
        topPanel.setBorder(new EmptyBorder(10,10,10,10));

        inputArea = new JTextArea(3, 25);
        inputArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        inputArea.setBorder(new TitledBorder("Enter Text"));

        JButton buildBtn = createButton("Build Tree", primary);
        JButton encodeBtn = createButton("Encode", secondary);
        JButton startDecodeBtn = createButton("Start Decode", accent);
        JButton nextStepBtn = createButton("Next Step", new Color(155, 89, 182));

        JTextField encodedField = new JTextField(20);
        encodedField.setBorder(new TitledBorder("Encoded Input"));

        buildBtn.addActionListener(e -> processText());
        encodeBtn.addActionListener(e -> encodeText());
        startDecodeBtn.addActionListener(e -> startDecoding(encodedField.getText()));
        nextStepBtn.addActionListener(e -> decodeStep());

        topPanel.add(new JScrollPane(inputArea));
        topPanel.add(buildBtn);
        topPanel.add(encodeBtn);
        topPanel.add(encodedField);
        topPanel.add(startDecodeBtn);
        topPanel.add(nextStepBtn);

        add(topPanel, BorderLayout.NORTH);

        // ===== TABLE =====
        freqTable = new JTable(new DefaultTableModel(new Object[]{"Char", "Freq"}, 0));
        freqTable.setRowHeight(25);
        freqTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        freqTable.getTableHeader().setBackground(primary);
        freqTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane freqPane = new JScrollPane(freqTable);
        freqPane.setBorder(new TitledBorder("Frequency Table"));

        // ===== TREE =====
        treePanel = new TreePanel();
        treePanel.setBackground(Color.WHITE);
        treePanel.setPreferredSize(new Dimension(2000, 1500));
        JScrollPane treeScroll = new JScrollPane(treePanel);
        treeScroll.setBorder(new TitledBorder("Huffman Tree"));

        // ===== CODE AREA =====
        codeArea = new JTextArea();
        codeArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        codeArea.setBackground(new Color(240, 255, 240));
        codeArea.setBorder(new TitledBorder("Output"));
        JScrollPane codePane = new JScrollPane(codeArea);

        JSplitPane bottom = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, freqPane, codePane);
        bottom.setDividerLocation(300);

        JSplitPane main = new JSplitPane(JSplitPane.VERTICAL_SPLIT, treeScroll, bottom);
        main.setDividerLocation(350);

        add(main, BorderLayout.CENTER);
    }

    // 🎨 Styled Button
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(new EmptyBorder(8, 15, 8, 15));
        return btn;
    }

    private void processText() {
        String text = inputArea.getText();
        if (text.isEmpty()) return;

        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        DefaultTableModel model = (DefaultTableModel) freqTable.getModel();
        model.setRowCount(0);
        for (var e : freq.entrySet()) {
            model.addRow(new Object[]{e.getKey(), e.getValue()});
        }

        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (var e : freq.entrySet()) pq.add(new Node(e.getKey(), e.getValue()));

        while (pq.size() > 1) {
            Node n1 = pq.poll();
            Node n2 = pq.poll();
            pq.add(new Node(n1.freq + n2.freq, n1, n2));
        }

        Node root = pq.poll();
        treePanel.setRoot(root);

        Map<Character, String> codes = new HashMap<>();
        generateCodes(root, "", codes);

        lastCodes = codes;
        decodeNode = root;

        codeArea.setText("Codes:\n");
        for (var e : codes.entrySet()) {
            codeArea.append(e.getKey() + " : " + e.getValue() + "\n");
        }
    }

    private void generateCodes(Node n, String s, Map<Character, String> map) {
        if (n == null) return;

        if (n.isLeaf() && s.isEmpty()) {
            map.put(n.ch, "0");
            return;
        }

        if (n.isLeaf()) map.put(n.ch, s);

        generateCodes(n.left, s + "0", map);
        generateCodes(n.right, s + "1", map);
    }

    private void encodeText() {
        String text = inputArea.getText();
        if (text.isEmpty() || lastCodes.isEmpty()) return;

        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append(lastCodes.get(c));
        }

        encodedText = sb.toString();
        codeArea.append("\nEncoded:\n" + encodedText + "\n");
    }

    private void startDecoding(String encoded) {
        if (encoded.isEmpty()) return;

        encodedText = encoded;
        decodeIndex = 0;
        currentDecode = "";
        decodeNode = treePanel.root;

        codeArea.append("\n--- Start Decoding ---\n");
    }

    private void decodeStep() {
        if (decodeNode == null || decodeIndex >= encodedText.length()) return;

        char bit = encodedText.charAt(decodeIndex);

        if (bit == '0') decodeNode = decodeNode.left;
        else decodeNode = decodeNode.right;

        decodeIndex++;

        treePanel.highlightNode = decodeNode;
        treePanel.repaint();

        if (decodeNode.isLeaf()) {
            currentDecode += decodeNode.ch;
            codeArea.append("Decoded: " + currentDecode + "\n");
            decodeNode = treePanel.root;
        }
    }

    class TreePanel extends JPanel {
        Node root;
        Node highlightNode = null;

        void setRoot(Node r) {
            root = r;
            repaint();
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (root != null)
                drawTree((Graphics2D) g, root, getWidth() / 2, 40, getWidth() / 4);
        }

        private void drawTree(Graphics2D g, Node n, int x, int y, int gap) {

            Color color;
            if (n == highlightNode) color = accent;
            else if (n.isLeaf()) color = new Color(255, 182, 193);
            else color = new Color(173, 216, 230);

            String label = n.isLeaf() ? n.ch + "(" + n.freq + ")" : "" + n.freq;

            int w = g.getFontMetrics().stringWidth(label) + 20;
            int h = 30;

            g.setColor(color);
            g.fillRoundRect(x - w / 2, y - h / 2, w, h, 20, 20);
            g.setColor(Color.BLACK);
            g.drawRoundRect(x - w / 2, y - h / 2, w, h, 20, 20);
            g.drawString(label, x - w / 2 + 10, y + 5);

            if (n.left != null) {
                g.draw(new Line2D.Float(x, y, x - gap, y + 80));
                drawTree(g, n.left, x - gap, y + 80, gap / 2);
            }

            if (n.right != null) {
                g.draw(new Line2D.Float(x, y, x + gap, y + 80));
                drawTree(g, n.right, x + gap, y + 80, gap / 2);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HuffmanVisualizer().setVisible(true));
    }
}