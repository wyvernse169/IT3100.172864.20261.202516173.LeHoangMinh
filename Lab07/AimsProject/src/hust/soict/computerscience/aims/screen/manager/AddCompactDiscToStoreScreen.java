package hust.soict.computerscience.aims.screen.manager;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector;
    private JTextField tfArtist;

    public AddCompactDiscToStoreScreen(Store store) {
        super(store);
        buildUI("Add CD");
    }

    @Override
    protected void addSpecificFields(JPanel formPanel) {
        formPanel.add(new JLabel("Director:"));
        tfDirector = new JTextField(20);
        formPanel.add(tfDirector);

        formPanel.add(new JLabel("Artist:"));
        tfArtist = new JTextField(20);
        formPanel.add(tfArtist);
    }

    @Override
    protected void handleAddAction() {
        String title = tfTitle.getText();
        String category = tfCategory.getText();
        float cost = Float.parseFloat(tfCost.getText());
        String director = tfDirector.getText();
        String artist = tfArtist.getText();

        CompactDisc cd = new CompactDisc(title, category, director, artist, cost);
        store.addMedia(cd);

        JOptionPane.showMessageDialog(this, "CD added successfully!");
        new StoreManagerScreen(store);
        dispose();
    }
}