package hust.soict.computerscience.aims.screen.manager;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfAuthors;

    public AddBookToStoreScreen(Store store) {
        super(store);
        buildUI("Add Book");
    }

    @Override
    protected void addSpecificFields(JPanel formPanel) {
        formPanel.add(new JLabel("Authors (comma-separated):"));
        tfAuthors = new JTextField(20);
        formPanel.add(tfAuthors);
    }

    @Override
    protected void handleAddAction() {
        String title = tfTitle.getText();
        String category = tfCategory.getText();
        float cost = Float.parseFloat(tfCost.getText());
        String authorsInput = tfAuthors.getText();

        Book book = new Book(title, category, cost);
        if (!authorsInput.trim().isEmpty()) {
            String[] authors = authorsInput.split(",");
            for (String author : authors) {
                book.addAuthor(author.trim());
            }
        }
        store.addMedia(book);

        JOptionPane.showMessageDialog(this, "Book added successfully!");
        new StoreManagerScreen(store);
        dispose();
    }
}