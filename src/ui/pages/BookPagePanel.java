package ui.pages;

import ui.main.MainFrame;
import model.Book;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import ui.components.RoundedButton;
import ui.components.RoundedPanel;


public class BookPagePanel extends JPanel {

    private MainFrame mainFrame;
    private JPanel gridPanel;
    private List<Book> allBooks;  // keeps all books
    private JScrollPane scrollPane;

    public BookPagePanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new BorderLayout());
        setBackground(new Color(245, 240, 234));

        JLabel title = new JLabel("All Books", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setBorder(new EmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // Initialize book list
        allBooks = new ArrayList<>();
        for (int i = 1; i <= 16; i++) {
            String category;
            if (i % 5 == 0) category = "Classic Literature";
            else if (i % 4 == 0) category = "Technology";
            else if (i % 3 == 0) category = "Mystery";
            else if (i % 2 == 0) category = "Historical";
            else category = "Romance";

            allBooks.add(new Book("Book Title " + i, "Author " + i, 10 + i,
                    "/images/book" + i + ".jpg", category));
            
        }

        gridPanel = new JPanel(new GridLayout(4, 4, 20, 20));
        gridPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        gridPanel.setOpaque(false);

        scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        displayBooks(allBooks);
    }

    // Display given books in grid
    public void displayBooks(List<Book> books) {
        gridPanel.removeAll(); // Remove old book cards
        for (Book book : books) {
            gridPanel.add(createBookCard(book)); // Create each card fresh
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    // Returns all books
    public List<Book> getAllBooks() {
        return allBooks;
    }

    // Filter books by search query
    public void filterBooks(String query) {
        if (query == null || query.trim().isEmpty()) {
            displayBooks(allBooks);
            return;
        }
        List<Book> filtered = allBooks.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(query.toLowerCase())
                        || b.getAuthor().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
        displayBooks(filtered);
    }

    // Filter books by category
    public List<Book> filterByCategory(String category) {
        return allBooks.stream()
                .filter(b -> b.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    private JPanel createBookCard(Book book) {
       RoundedPanel card = new RoundedPanel(20, Color.WHITE); // slightly rounder
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(10, 10, 10, 10));
        card.setOpaque(false);

       


        JLabel imgLabel = new JLabel();
        imgLabel.setPreferredSize(new Dimension(150, 220));
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(book.getImagePath()));
            Image scaled = icon.getImage().getScaledInstance(150, 220, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            imgLabel.setText("No Image");
            imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        }

        JLabel t = new JLabel(book.getTitle());
        t.setFont(new Font("Serif", Font.BOLD, 16));
        t.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel a = new JLabel(book.getAuthor());
        a.setFont(new Font("Serif", Font.PLAIN, 14));
        a.setForeground(Color.GRAY);
        a.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel p = new JLabel("DA " + book.getPrice());
        p.setFont(new Font("Serif", Font.BOLD, 16));
        p.setForeground(new Color(120, 80, 40));
        p.setAlignmentX(Component.CENTER_ALIGNMENT);

        RoundedButton addBtn = new RoundedButton("Add to Cart");
        addBtn.addActionListener(e -> mainFrame.addToCart(book));
        addBtn.setBackground(new Color(140, 110, 60));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        addBtn.setBorderPainted(false); // removes the rectangle border
        addBtn.setContentAreaFilled(false); // important if using custom paintComponent
        addBtn.setFocusPainted(false); // remove focus rectangle


        // ---------- CLICK BOOK TO SHOW DETAILS ----------
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                mainFrame.showProductDetails(book);
            }
        });

        card.add(imgLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(t);
        card.add(a);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(p);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(addBtn);

        return card;
    }
}
