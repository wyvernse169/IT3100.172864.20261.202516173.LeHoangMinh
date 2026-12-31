package hust.soict.computerscience.test.screen.customer.store;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.screen.customer.controller.ViewStoreController;
import hust.soict.computerscience.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestViewStoreScreen extends Application {
    private static Store store;
    private static Cart cart;

    @Override
    public void start(Stage primaryStage) throws Exception {
        final String STORE_FXML_FILE_PATH = "/hust/soict/computerscience/aims/screen/customer/view/Store.fxml";
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
        ViewStoreController viewStoreController = new ViewStoreController(store, cart);
        fxmlLoader.setController(viewStoreController);
        Parent root = fxmlLoader.load();

        primaryStage.setTitle("Store");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        store = new Store();
        cart = new Cart();

        store.addMedia(new DigitalVideoDisc("Harry Potter and the Philosopher's Stone (2001)", "Fantasy", "Chris Columbus", 152, 3.0f));
        store.addMedia(new DigitalVideoDisc("Harry Potter and the Chamber of Secrets (2002)", "Fantasy", "Chris Columbus", 161, 3.5f));
        store.addMedia(new DigitalVideoDisc("Harry Potter and the Prisoner of Azkaban (2004)", "Fantasy", "Alfonso Cuaron", 142, 5.0f));
        store.addMedia(new DigitalVideoDisc("Harry Potter and the Goblet of Fire (2005)", "Fantasy", "Mike Newell", 157, 4.5f));

        // 1 DVD có length = 0 để kiểm thử PlayerException
        store.addMedia(new DigitalVideoDisc("Broken DVD (Test Exception)", "Fantasy", "Unknown", 0, 1.0f));

        CompactDisc cd = new CompactDisc("Future Nostalgia", "Pop", "Dua Lipa", "Dua Lipa", 9.6f);
        cd.addTrack(new Track("Don't Start Now", 3));
        cd.addTrack(new Track("Levitating", 4));
        store.addMedia(cd);

        store.addMedia(new Book("The Hunger Games", "Sci-Fi", 5.5f));
        store.addMedia(new Book("Catching Fire", "Sci-Fi", 4.9f));
        store.addMedia(new Book("Mockingjay", "Sci-Fi", 5.1f));

        launch(args);
    }
}