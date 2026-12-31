package hust.soict.computerscience.aims.screen.manager;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector;
    private JTextField tfLength;

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store);
        buildUI("Add DVD");
    }

    @Override
    protected void addSpecificFields(JPanel formPanel) {
        formPanel.add(new JLabel("Director:"));
        tfDirector = new JTextField(20);
        formPanel.add(tfDirector);

        formPanel.add(new JLabel("Length:"));
        tfLength = new JTextField(20);
        formPanel.add(tfLength);
    }

    @Override
    protected void handleAddAction() {
        String title = tfTitle.getText();
        String category = tfCategory.getText();
        float cost = Float.parseFloat(tfCost.getText());
        String director = tfDirector.getText();
        int length = Integer.parseInt(tfLength.getText());

        DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, length, cost);
        store.addMedia(dvd);

        JOptionPane.showMessageDialog(this, "DVD added successfully!");
        new StoreManagerScreen(store);
        dispose();
    }
}