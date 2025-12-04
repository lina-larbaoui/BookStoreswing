package ui.pages;

import model.Book;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.net.URL;

public class CartItemPanel extends JPanel {

    private JLabel quantityLabel, priceLabel;
    private int quantity;
    private double unitPrice;

    public CartItemPanel(Book book, int initialQuantity, ActionListener updateCartListener) {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 238, 230));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        this.quantity = initialQuantity;
        this.unitPrice = book.getPrice();

        // Image
        JLabel imgLabel = new JLabel();
        imgLabel.setPreferredSize(new Dimension(80, 100));
        ImageIcon icon = new ImageIcon(getClass().getResource(book.getImagePath()));
        Image scaled = icon.getImage().getScaledInstance(80, 100, Image.SCALE_SMOOTH);
        imgLabel.setIcon(new ImageIcon(scaled));

        // Info Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);

        JLabel titleLabel = new JLabel(book.getTitle());
        titleLabel.setFont(new Font("Serif", Font.BOLD, 14));

        JLabel authorLabel = new JLabel("by " + book.getAuthor());
        authorLabel.setFont(new Font("Serif", Font.PLAIN, 12));

        priceLabel = new JLabel("Price: " + String.format("%.2f", book.getPrice()) + " DA");
        priceLabel.setFont(new Font("Serif", Font.PLAIN, 13));

        infoPanel.add(titleLabel);
        infoPanel.add(authorLabel);
        infoPanel.add(priceLabel);

        // Quantity Panel
        JPanel qtyPanel = new JPanel(new FlowLayout());
        qtyPanel.setOpaque(false);

        JButton minusBtn = new JButton("-");
        quantityLabel = new JLabel(String.valueOf(quantity));
        JButton plusBtn = new JButton("+");

        minusBtn.addActionListener(e -> {
            if (quantity > 1) quantity--;
            quantityLabel.setText(String.valueOf(quantity));
            priceLabel.setText("Price: " + String.format("%.2f", unitPrice * quantity) + " DA");
            updateCartListener.actionPerformed(e);
        });

        plusBtn.addActionListener(e -> {
            quantity++;
            quantityLabel.setText(String.valueOf(quantity));
            priceLabel.setText("Price: " + String.format("%.2f", unitPrice * quantity) + " DA");
            updateCartListener.actionPerformed(e);
        });

        qtyPanel.add(minusBtn);
        qtyPanel.add(quantityLabel);
        qtyPanel.add(plusBtn);

        // Delete button
        JButton delete = new JButton();
        try {
            // Load resource via ClassLoader
            ImageIcon trashIcon = new ImageIcon(
                new ImageIcon(
                    getClass().getClassLoader().getResource("icons/trash.png")
                ).getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)
            );
            delete.setIcon(trashIcon);
        } catch (Exception e) {
            delete.setText("X"); // fallback
        }
        delete.setBackground(new Color(0xC8A263));
        delete.setFocusPainted(false);
        delete.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return quantity * unitPrice;
    }
}
