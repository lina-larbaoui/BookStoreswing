package ui.components;

import ui.main.MainFrame;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class NavigationPanel extends JPanel {

    public JButton shopAllBooksBtn, romanceBtn, historicalBtn, mysteryBtn, technologyBtn, classicBtn;

    private MainFrame mainFrame;
    private List<JButton> buttons = new ArrayList<>();

    private Color defaultColor = new Color(140, 110, 60);
    private Color selectedColor = new Color(204, 150, 0); // #CC9600

    public NavigationPanel(MainFrame parentFrame) {
        this.mainFrame = parentFrame;

        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        setBackground(new Color(245, 240, 234)); // #F5F0EA

        shopAllBooksBtn = createButton("Shop All Books");
        romanceBtn = createButton("Romance");
        historicalBtn = createButton("Historical");
        mysteryBtn = createButton("Mystery");
        technologyBtn = createButton("Technology");
        classicBtn = createButton("Classic Literature");

        // Add to panel
        add(shopAllBooksBtn);
        add(romanceBtn);
        add(historicalBtn);
        add(mysteryBtn);
        add(technologyBtn);
        add(classicBtn);

        // Add to list for group behavior
        buttons.add(shopAllBooksBtn);
        buttons.add(romanceBtn);
        buttons.add(historicalBtn);
        buttons.add(mysteryBtn);
        buttons.add(technologyBtn);
        buttons.add(classicBtn);

        // ---------- BUTTON ACTIONS ----------
        shopAllBooksBtn.addActionListener(e -> {
            mainFrame.getBookPage().displayBooks(mainFrame.getBookPage().getAllBooks());
            mainFrame.showBooksPage();
            setSelectedButton(shopAllBooksBtn);
        });

        romanceBtn.addActionListener(e -> {
            mainFrame.getBookPage().displayBooks(mainFrame.getBookPage().filterByCategory("Romance"));
            mainFrame.showBooksPage();
            setSelectedButton(romanceBtn);
        });

        historicalBtn.addActionListener(e -> {
            mainFrame.getBookPage().displayBooks(mainFrame.getBookPage().filterByCategory("Historical"));
            mainFrame.showBooksPage();
            setSelectedButton(historicalBtn);
        });

        mysteryBtn.addActionListener(e -> {
            mainFrame.getBookPage().displayBooks(mainFrame.getBookPage().filterByCategory("Mystery"));
            mainFrame.showBooksPage();
            setSelectedButton(mysteryBtn);
        });

        technologyBtn.addActionListener(e -> {
            mainFrame.getBookPage().displayBooks(mainFrame.getBookPage().filterByCategory("Technology"));
            mainFrame.showBooksPage();
            setSelectedButton(technologyBtn);
        });

        classicBtn.addActionListener(e -> {
            mainFrame.getBookPage().displayBooks(mainFrame.getBookPage().filterByCategory("Classic Literature"));
            mainFrame.showBooksPage();
            setSelectedButton(classicBtn);
        });

        // NO default selection on startup
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Serif", Font.BOLD, 16));
        btn.setBackground(defaultColor);
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // --- NEW: remove rectangle ---
        btn.setFocusPainted(false);      // remove focus border
        btn.setContentAreaFilled(false); // remove default rectangle fill
        btn.setBorderPainted(false);     // remove border line
        btn.setOpaque(true);             // keep background color visible

        return btn;
    }

    // Update button colors to show selected
    private void setSelectedButton(JButton selectedBtn) {
        for (JButton btn : buttons) {
            if (btn == selectedBtn) {
                btn.setBackground(selectedColor);
            } else {
                btn.setBackground(defaultColor);
            }
        }
    }
}
