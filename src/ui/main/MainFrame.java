package ui.main;

import ui.components.FooterPanel;
import ui.components.HeaderPanel;
import ui.components.NavigationPanel;
import ui.pages.BookPagePanel;
import ui.pages.HomePagePanel;
import ui.pages.CartPageFrame;
import ui.pages.AccountPagePanel;
import ui.pages.ProductDetailPanel;
import model.Book;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class MainFrame extends JFrame {

    private JPanel centerContainer;        // center area we replace
    private HomePagePanel homePage;
    private BookPagePanel bookPage;
    private AccountPagePanel accountPage;

    public HeaderPanel header;
    public NavigationPanel navBar;

    // Cart data
    public Map<Book, Integer> cartItems = new HashMap<>();

    public MainFrame() {
        setTitle("Libris - Bookstore");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 820);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------- TOP (HEADER + NAVIGATION) ----------
        // Pass MainFrame to header and nav so they can call back
        header = new HeaderPanel(this);
        navBar = new NavigationPanel(this);

        // place header at top and navigation right under it
        JPanel topWrapper = new JPanel();
        topWrapper.setLayout(new BoxLayout(topWrapper, BoxLayout.Y_AXIS));
        topWrapper.add(header);
        topWrapper.add(navBar);
        add(topWrapper, BorderLayout.NORTH);

        // ---------- CENTER (content area that changes) ----------
        centerContainer = new JPanel(new BorderLayout());
        add(centerContainer, BorderLayout.CENTER);

        // prepare pages
        homePage = new HomePagePanel(this);
        bookPage = new BookPagePanel(this);
        accountPage = new AccountPagePanel();

        // show home initially
        setContentPanel(homePage);

        // ---------- FOOTER ----------
        FooterPanel footer = new FooterPanel();
        add(footer, BorderLayout.SOUTH);

        // ---------- HEADER / NAV HOOKS ----------
        header.homeBtn.addActionListener(e -> showHomePage());

        header.cartBtn.addActionListener(e -> {
            if (cartItems.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Your cart is empty!");
            } else {
                new CartPageFrame(this).setVisible(true);
            }
        });

        // If your header has a search button / field it should call mainFrame.searchBooks(query),
        // HeaderPanel's constructor should already be wired to call searchBooks on this MainFrame.

        setVisible(true);
    }

    // ---------------- swapping center content ----------------
    public void setContentPanel(JPanel panel) {
        centerContainer.removeAll();
        centerContainer.add(panel, BorderLayout.CENTER);
        centerContainer.revalidate();
        centerContainer.repaint();
    }

    // Convenience pages
    public void showHomePage() {
        setContentPanel(homePage);
    }

    public void showBooksPage() {
        setContentPanel(bookPage);
    }

    public void showAccountPage() {
        setContentPanel(accountPage);
    }

    // --------------- search / book helpers -------------------
    // called by HeaderPanel when user searches
    public void searchBooks(String query) {
        showBooksPage();
        bookPage.filterBooks(query);
    }

    // called by NavigationPanel's "Shop All Books" to reset
    public void displayAllBooks() {
        bookPage.displayBooks(bookPage.getAllBooks());
        showBooksPage();
    }

    // expose bookPage safely
    public BookPagePanel getBookPage() {
        return bookPage;
    }

    // show product details in center while keeping header/nav/footer
    public void showProductDetails(Book book) {
        setContentPanel(new ProductDetailPanel(this, book));
    }

    // ---------------- cart helpers ---------------------------
    public void addToCart(Book book) {
        // Merge with 1 only if the book exists, otherwise set to 1
        cartItems.put(book, cartItems.getOrDefault(book, 0) + 1);
        updateCartCount(); // update header
    }

 public void updateCartCount() {
        int total = cartItems.values().stream().mapToInt(Integer::intValue).sum();
        header.updateCartCount(total);
    }

    public java.util.List<Book> getCartBooks() {
        return new java.util.ArrayList<>(cartItems.keySet());
    }
}
