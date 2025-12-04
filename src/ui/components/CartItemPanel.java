package ui.components;

import model.Book;
import ui.pages.CartPageFrame;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class CartItemPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private Book book;
    private int quantity;
    private JLabel qtyLabel, priceLabel;
    private CartPageFrame parentFrame;

    public CartItemPanel(Book book, int quantity, CartPageFrame parentFrame) {
        this.book = book;
        this.quantity = quantity;
        this.parentFrame = parentFrame;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        setBackground(Color.WHITE);
        setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        // --- Book Image ---
        JLabel imgLabel = new JLabel();
        String path = book.getImagePath();
        URL imgUrl = getClass().getResource(path);
        if (imgUrl != null) {
            ImageIcon icon = new ImageIcon(imgUrl);
            Image img = icon.getImage().getScaledInstance(60, 80, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(img));
        } else {
            imgLabel.setText("[No Image]");
            imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
            imgLabel.setPreferredSize(new Dimension(60, 80));
            imgLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        }
        add(imgLabel, BorderLayout.WEST);

        // --- Info Panel ---
        JPanel infoPanel = new JPanel(new GridLayout(3, 1));
        infoPanel.setOpaque(false);
        JLabel titleLabel = new JLabel("<html><b>" + book.getTitle() + "</b></html>");
        JLabel authorLabel = new JLabel("by " + book.getAuthor());
        priceLabel = new JLabel(this.quantity * book.getPrice() + " DA"); // total price
        priceLabel.setForeground(new Color(0x4B330B)); // brown
        infoPanel.add(titleLabel);
        infoPanel.add(authorLabel);
        infoPanel.add(priceLabel);
        add(infoPanel, BorderLayout.CENTER);

        // --- Controls ---
        JPanel controls = new JPanel();
        controls.setOpaque(false);

        JButton minus = createStyledButton("-");
        JButton plus = createStyledButton("+");

        JButton delete = new JButton();
        URL trashUrl = getClass().getClassLoader().getResource("images/trash.png");
        if (trashUrl != null) {
            ImageIcon icon = new ImageIcon(new ImageIcon(trashUrl)
                    .getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH));
            delete.setIcon(icon);
        } else {
            delete.setText("X");
            System.err.println("⚠️ Trash icon not found! Make sure it is in src/icons/");
        }
        delete.setBackground(new Color(0xC8A263));
        delete.setFocusPainted(false);
        delete.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        qtyLabel = new JLabel(String.valueOf(this.quantity), SwingConstants.CENTER);
        qtyLabel.setFont(new Font("Serif", Font.BOLD, 16));
        qtyLabel.setPreferredSize(new Dimension(30, 30));

        minus.addActionListener(e -> {
            if (this.quantity > 1) {
                this.quantity--;
                updateLabels();
            }
        });

        plus.addActionListener(e -> {
            this.quantity++;
            updateLabels();
        });

        delete.addActionListener(e -> parentFrame.removeBook(this));

        controls.add(minus);
        controls.add(qtyLabel);
        controls.add(plus);
        controls.add(delete);
        add(controls, BorderLayout.EAST);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(0xC8A263));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return btn;
    }

    private void updateLabels() {
        qtyLabel.setText(String.valueOf(this.quantity));
        priceLabel.setText(this.quantity * book.getPrice() + " DA");
        parentFrame.updateSummary();
    }

    public Book getBook() { return book; }
    public int getQuantity() { return quantity; }
    public double getTotalPrice() { return quantity * book.getPrice(); }
}
