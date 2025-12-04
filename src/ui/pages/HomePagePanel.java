package ui.pages;

import ui.main.MainFrame;
import model.Book;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import ui.components.RoundedButton;
import ui.components.RoundedPanel;

public class HomePagePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private MainFrame mainFrame; // reference to MainFrame

    public HomePagePanel(MainFrame frame) {
        this.mainFrame = frame;

        setLayout(new BorderLayout());
        setBackground(new Color(245, 240, 234));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        // -------------------- HERO SECTION --------------------
        JPanel hero = new JPanel();
        hero.setLayout(new BoxLayout(hero, BoxLayout.X_AXIS));
        hero.setOpaque(false);
        hero.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel welcome = new JLabel("<html><div style='width:500px; font-family:Serif; font-size:16pt;'>"
                + "Welcome to Libris!<br><br>"
                + "It’s a pleasure to have you here. Whether you’re searching for timeless classics, modern bestsellers, "
                + "or something completely new, I’m here to guide you.<br><br>"
                + "Enjoy your visit and happy reading!"
                + "</div></html>");
        welcome.setBorder(new EmptyBorder(20, 20, 20, 20));
        hero.add(welcome);

        hero.add(Box.createRigidArea(new Dimension(20,0)));

        JLabel heroImg = new JLabel();
        heroImg.setPreferredSize(new Dimension(502, 752));
        loadHeroImage(heroImg, "/images/heror.jpg");
        hero.add(heroImg);

        content.add(hero);

        // -------------------- TITLE: Recommended Books --------------------
        JLabel recommendedTitle = new JLabel("Recommended Books");
        recommendedTitle.setFont(new Font("Serif", Font.BOLD, 28));
        recommendedTitle.setBorder(new EmptyBorder(40, 20, 20, 20));
        recommendedTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(recommendedTitle);

        // -------------------- BOOKS GRID (4 books) --------------------
        JPanel booksGrid = new JPanel(new GridLayout(1, 4, 20, 20));
        booksGrid.setBorder(new EmptyBorder(20, 20, 20, 20));
        booksGrid.setOpaque(false);

        // Example books
     // Example books with categories
        booksGrid.add(createBookCard(new Book("It Ends With Us", "Colleen Hoover", 1200, "/images/book1.jpg", "Romance")));
        booksGrid.add(createBookCard(new Book("AI for Data Science", "Yunus Emrah Bulut", 1800, "/images/book2.jpg", "Technology")));
        booksGrid.add(createBookCard(new Book("L’Algerie des Algeriens", "Mahfoud Kaddache", 900, "/images/book3.jpg", "Historical")));
        booksGrid.add(createBookCard(new Book("WHO’S THERE ?", "John Doe", 2500, "/images/book4.jpg", "Mystery")));


        content.add(booksGrid);

        // -------------------- SCROLL PANE --------------------
        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadHeroImage(JLabel target, String resourcePath) {
        URL u = getClass().getResource(resourcePath);
        if (u != null) {
            try {
                BufferedImage src = ImageIO.read(u);
                Image scaled = src.getScaledInstance(
                        target.getPreferredSize().width,
                        target.getPreferredSize().height,
                        Image.SCALE_SMOOTH
                );
                target.setIcon(new ImageIcon(scaled));
            } catch (IOException e) {}
        }
    }

    private JPanel createBookCard(Book book) {
        RoundedPanel card = new RoundedPanel(15, Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(10, 10, 10, 10));
        card.setOpaque(false);

        JLabel imgLabel = new JLabel();
        imgLabel.setPreferredSize(new Dimension(140, 200));
        imgLabel.setOpaque(false);
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(book.getImagePath()));
            Image scaled = icon.getImage().getScaledInstance(140, 200, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            imgLabel.setText("No Image");
            imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        }

        JLabel titleLabel = new JLabel("<html><b>" + book.getTitle() + "</b></html>");
        titleLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setOpaque(false);

        JLabel authorLabel = new JLabel(book.getAuthor());
        authorLabel.setForeground(Color.GRAY);
        authorLabel.setFont(new Font("Serif", Font.PLAIN, 14));
        authorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        authorLabel.setOpaque(false);

        JLabel priceLabel = new JLabel("DA " + book.getPrice());
        priceLabel.setForeground(new Color(120, 80, 40));
        priceLabel.setFont(new Font("Serif", Font.BOLD, 15));
        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        priceLabel.setOpaque(false);

        RoundedButton addBtn = new RoundedButton("Add to Cart");
        addBtn.setBackground(new Color(140, 110, 60));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setContentAreaFilled(false); // remove default rectangle
        addBtn.setBorderPainted(false);
        addBtn.setOpaque(false);
        addBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        addBtn.addActionListener(e -> mainFrame.addToCart(book));

        card.add(imgLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(titleLabel);
        card.add(authorLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(priceLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(addBtn);

        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                mainFrame.showProductDetails(book);
            }
        });

        return card;
    }

}
