package ui.pages;

import ui.main.MainFrame;
import model.Book;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import ui.components.RoundedButton;

public class ProductDetailPanel extends JPanel {

    private MainFrame mainFrame;
    private Book book;

    public ProductDetailPanel(MainFrame frame, Book book) {
        this.mainFrame = frame;
        this.book = book;

        setLayout(new BorderLayout());
        setBackground(new Color(245, 240, 234));

        // ------------------ MAIN WRAPPER ------------------
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.X_AXIS));
        container.setBorder(new EmptyBorder(40, 40, 40, 40));
        container.setOpaque(false);

        // ------------------ LEFT DECORATIVE RECTANGLE ------------------
        JPanel leftRect = new JPanel();
        leftRect.setPreferredSize(new Dimension(120, 0));
        leftRect.setBackground(new Color(230, 220, 210));
        container.add(leftRect);

        container.add(Box.createRigidArea(new Dimension(40, 0)));

        // ------------------ MIDDLE BOOK IMAGE ------------------
        JLabel imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(300, 420));
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(book.getImagePath()));
            Image scaled = icon.getImage().getScaledInstance(300, 420, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            imageLabel.setText("No Image");
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        }
        container.add(imageLabel);

        container.add(Box.createRigidArea(new Dimension(40, 0)));

        // ------------------ RIGHT INFO SECTION ------------------
        JPanel info = new RoundedPanel(20, new Color(255, 250, 240));
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);
        info.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("<html><h1>" + book.getTitle() + "</h1></html>");
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(titleLabel);

        // Category
     // Category
        JLabel category = new JLabel("Category: " + book.getCategory());
        category.setFont(new Font("Serif", Font.ITALIC, 16));
        category.setForeground(new Color(90, 60, 30));
        category.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(category);


        // About This Book
        JLabel aboutTitle = new JLabel("<html><h2>About This Book</h2></html>");
        aboutTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(aboutTitle);

        JTextArea description = new JTextArea(
                "This is a short description of the book. You can replace this text with "
                        + "a real summary later. It supports multiple lines and wraps automatically."
        );
        description.setWrapStyleWord(true);
        description.setLineWrap(true);
        description.setEditable(false);
        description.setFont(new Font("Serif", Font.PLAIN, 15));
        description.setBackground(new Color(255, 250, 240));
        description.setBorder(new EmptyBorder(10, 0, 10, 0));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(description);

        info.add(Box.createRigidArea(new Dimension(0, 20)));

        // Price
        JLabel priceLabel = new JLabel("Price: DA " + book.getPrice());
        priceLabel.setFont(new Font("Serif", Font.BOLD, 20));
        priceLabel.setForeground(new Color(140, 90, 50));
        priceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.add(priceLabel);

        info.add(Box.createRigidArea(new Dimension(0, 20)));

        // Add to cart button
        RoundedButton addBtn = new RoundedButton("Add to Cart");
        addBtn.addActionListener(e -> mainFrame.addToCart(book));

        addBtn.addActionListener(e -> mainFrame.addToCart(book));
        info.add(addBtn);

        container.add(info);
        add(container, BorderLayout.CENTER);
    }

    // ---------------- Rounded Button ----------------
    private JButton createRoundedButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(140, 110, 60));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Serif", Font.BOLD, 16));
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setUI(new RoundedButtonUI(15, new Color(140, 110, 60)));
        return btn;
    }

    // ---------------- Rounded Panel ----------------
    static class RoundedPanel extends JPanel {
        private int cornerRadius;
        private Color bgColor;

        public RoundedPanel(int radius, Color bgColor) {
            this.cornerRadius = radius;
            this.bgColor = bgColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        }
    }

    // ---------------- Rounded Button UI ----------------
    static class RoundedButtonUI extends javax.swing.plaf.basic.BasicButtonUI {
        private int radius;
        private Color bgColor;

        public RoundedButtonUI(int radius, Color bgColor) {
            this.radius = radius;
            this.bgColor = bgColor;
        }

        @Override
        public void installUI(JComponent c) {
            super.installUI(c);
            c.setOpaque(false);
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton b = (AbstractButton) c;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // background
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, b.getWidth(), b.getHeight(), radius, radius);

            // text
            g2.setColor(b.getForeground());
            FontMetrics fm = g2.getFontMetrics();
            int x = (b.getWidth() - fm.stringWidth(b.getText())) / 2;
            int y = (b.getHeight() + fm.getAscent()) / 2 - 2;
            g2.setFont(b.getFont());
            g2.drawString(b.getText(), x, y);

            g2.dispose();
        }
    }
}
