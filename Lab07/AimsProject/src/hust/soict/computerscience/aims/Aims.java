package hust.soict.computerscience.aims;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.exception.LimitExceededException;
import hust.soict.computerscience.aims.exception.PlayerException;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class Aims {
    private static Store store = new Store();
    private static Cart cart = new Cart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initSampleStore();

        int choice;
        do {
            showMenu();
            choice = readInt();
            switch (choice) {
                case 1:
                    viewStore();
                    break;
                case 2:
                    updateStore();
                    break;
                case 3:
                    seeCurrentCart();
                    break;
                case 0:
                    System.out.println("Exiting AIMS. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 0-1-2-3.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void initSampleStore() {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladin", "Animation", 18.99f);

        Book book1 = new Book("Clean Code", "Programming", 35.50f);
        book1.addAuthor("Robert C. Martin");

        CompactDisc cd1 = new CompactDisc("Hybrid Theory", "Rock", "Linkin Park", "Don Gilmore", 15.99f);
        cd1.addTrack(new Track("Papercut", 184));
        cd1.addTrack(new Track("In the End", 216));

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);
        store.addMedia(book1);
        store.addMedia(cd1);
    }

    public static void showMenu() {
        System.out.println("\nAIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu(boolean isPlayable) {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        if (isPlayable) {
            System.out.println("2. Play");
        }
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println(isPlayable ? "Please choose a number: 0-1-2" : "Please choose a number: 0-1");
    }

    public static void cartMenu() {
        System.out.println("\nOptions: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static void playMedia(Playable playable) {
        try {
            playable.play();
        } catch (PlayerException e) {
            System.err.println(e.getMessage());
            System.err.println(e.toString());
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Illegal Media Length",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static void addMediaToCart(Media media) {
        try {
            cart.addMedia(media);
            if (media instanceof DigitalVideoDisc) {
                System.out.println("Number of DVDs in current cart: " + cart.countDVDs());
            }
        } catch (LimitExceededException e) {
            System.err.println(e.getMessage());
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Cart Limit Exceeded",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static void viewStore() {
        int choice;
        do {
            store.print();
            storeMenu();
            choice = readInt();
            switch (choice) {
                case 1:
                    seeMediaDetails();
                    break;
                case 2:
                    addMediaToCartFromStore();
                    break;
                case 3:
                    playMediaFromStore();
                    break;
                case 4:
                    seeCurrentCart();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option. Please choose 0-1-2-3-4.");
            }
        } while (choice != 0);
    }

    private static void seeMediaDetails() {
        System.out.print("Enter the title of the media: ");
        String title = scanner.nextLine().trim();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media not found with title: " + title);
            return;
        }
        System.out.println("\n" + media.toString());
        boolean isPlayable = media instanceof Playable;
        int choice;
        do {
            mediaDetailsMenu(isPlayable);
            choice = readInt();
            switch (choice) {
                case 1:
                    addMediaToCart(media);
                    break;
                case 2:
                    if (isPlayable) {
                        playMedia((Playable) media);
                    } else {
                        System.out.println("This media cannot be played.");
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    private static void addMediaToCartFromStore() {
        System.out.print("Enter the title of the media to add to cart: ");
        String title = scanner.nextLine().trim();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media not found with title: " + title);
            return;
        }
        addMediaToCart(media);
    }

    private static void playMediaFromStore() {
        System.out.print("Enter the title of the media to play: ");
        String title = scanner.nextLine().trim();
        Media media = store.findByTitle(title);
        if (media == null) {
            System.out.println("Media not found with title: " + title);
            return;
        }
        if (media instanceof Playable) {
            playMedia((Playable) media);
        } else {
            System.out.println("Cannot play this type of media: " + media.getTitle());
        }
    }

    private static void updateStore() {
        System.out.println("\nUpdate Store:");
        System.out.println("1. Add a media to store");
        System.out.println("2. Remove a media from store");
        System.out.println("0. Back");
        System.out.print("Choose an option: ");
        int choice = readInt();

        if (choice == 1) {
            addMediaToStoreMenu();
        } else if (choice == 2) {
            System.out.print("Enter the title of the media to remove: ");
            String title = scanner.nextLine().trim();
            Media media = store.findByTitle(title);
            if (media == null) {
                System.out.println("Media not found in store: " + title);
            } else {
                store.removeMedia(media);
            }
        }
    }

    private static void addMediaToStoreMenu() {
        System.out.println("Select media type: 1. Book | 2. DVD | 3. CD");
        int type = readInt();
        if (type < 1 || type > 3) {
            System.out.println("Invalid media type.");
            return;
        }

        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter category: ");
        String category = scanner.nextLine().trim();
        System.out.print("Enter cost: ");
        float cost = readFloat();

        try {
            if (type == 1) {
                Book book = new Book(title, category, cost);
                System.out.print("Enter authors (separated by comma): ");
                String[] authors = scanner.nextLine().split(",");
                for (String author : authors) {
                    book.addAuthor(author.trim());
                }
                store.addMedia(book);
            } else if (type == 2) {
                System.out.print("Enter director: ");
                String director = scanner.nextLine().trim();
                System.out.print("Enter length: ");
                int length = readInt();
                store.addMedia(new DigitalVideoDisc(title, category, director, length, cost));
            } else {
                System.out.print("Enter artist: ");
                String artist = scanner.nextLine().trim();
                System.out.print("Enter director: ");
                String director = scanner.nextLine().trim();
                CompactDisc cd = new CompactDisc(title, category, artist, director, cost);
                System.out.print("Enter number of tracks: ");
                int n = readInt();
                for (int i = 1; i <= n; i++) {
                    System.out.print("Track " + i + " title: ");
                    String tTitle = scanner.nextLine().trim();
                    System.out.print("Track " + i + " length: ");
                    int tLength = readInt();
                    cd.addTrack(new Track(tTitle, tLength));
                }
                store.addMedia(cd);
            }
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static void seeCurrentCart() {
        int choice;
        do {
            cart.print();
            cartMenu();
            choice = readInt();
            switch (choice) {
                case 1:
                    filterCart();
                    break;
                case 2:
                    sortCart();
                    break;
                case 3:
                    removeMediaFromCart();
                    break;
                case 4:
                    playMediaInCart();
                    break;
                case 5:
                    System.out.println("An order is created! Your cart is now empty.");
                    cart.emptyCart();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option. Please choose 0-1-2-3-4-5.");
            }
        } while (choice != 0);
    }

    private static void filterCart() {
        System.out.println("Filter by: 1. ID | 2. Title");
        int opt = readInt();
        if (opt == 1) {
            System.out.print("Enter ID: ");
            cart.searchById(readInt());
        } else if (opt == 2) {
            System.out.print("Enter title: ");
            cart.searchByTitle(scanner.nextLine().trim());
        } else {
            System.out.println("Invalid option.");
        }
    }

    private static void sortCart() {
        System.out.println("Sort by: 1. Title | 2. Cost");
        int opt = readInt();
        if (opt == 1) {
            cart.sortByTitleCost();
        } else if (opt == 2) {
            cart.sortByCostTitle();
        } else {
            System.out.println("Invalid option.");
        }
    }

    private static void removeMediaFromCart() {
        System.out.print("Enter title of media to remove from cart: ");
        String title = scanner.nextLine().trim();
        Media media = cart.findByTitle(title);
        if (media == null) {
            System.out.println("Media not found in cart: " + title);
        } else {
            cart.removeMedia(media);
        }
    }

    private static void playMediaInCart() {
        System.out.print("Enter title of media to play: ");
        String title = scanner.nextLine().trim();
        Media media = cart.findByTitle(title);
        if (media == null) {
            System.out.println("Media not found in cart: " + title);
            return;
        }
        if (media instanceof Playable) {
            playMedia((Playable) media);
        } else {
            System.out.println("Cannot play this type of media: " + media.getTitle());
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private static float readFloat() {
        while (true) {
            try {
                return Float.parseFloat(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}