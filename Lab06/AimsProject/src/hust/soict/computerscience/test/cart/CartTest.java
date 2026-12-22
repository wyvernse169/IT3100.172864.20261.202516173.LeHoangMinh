package hust.soict.computerscience.test.cart;

import java.util.ArrayList;
import java.util.List;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Track;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        cart.addMedia(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        cart.addMedia(dvd2);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);
        cart.addMedia(dvd3);

        Book book = new Book("Java Programming", "Education", 29.99f);
        book.addAuthor("James Gosling");
        cart.addMedia(book);

        CompactDisc cd = new CompactDisc("Greatest Hits", "Pop", "Queen", "Roy Thomas Baker", 15.50f);
        cd.addTrack(new Track("Bohemian Rhapsody", 355));
        cd.addTrack(new Track("We Will Rock You", 122));
        cart.addMedia(cd);

        // Test print
        cart.print();

        // Test search methods
        System.out.println("\n--- Search by ID ---");
        cart.searchById(dvd1.getId());
        cart.searchById(999);

        System.out.println("\n--- Search by Title ---");
        cart.searchByTitle("Star");
        cart.searchByTitle("Harry Potter");

        // Test sorting (Section 17)
        System.out.println("\n--- Sort by Title then Cost ---");
        cart.sortByTitleCost();

        System.out.println("\n--- Sort by Cost then Title ---");
        cart.sortByCostTitle();

        // Test Polymorphism with toString() (Section 16)
        System.out.println("\n--- Polymorphism Test ---");
        List<Media> mediae = new ArrayList<Media>();
        mediae.add(cd);
        mediae.add(dvd1);
        mediae.add(book);
        for (Media m : mediae) {
            System.out.println(m.toString());
        }
    }
}