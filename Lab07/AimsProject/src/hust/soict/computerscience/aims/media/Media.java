package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public abstract class Media implements Comparable<Media> {
    private static int nbMedia = 0;

    private int id;
    private String title;
    private String category;
    private float cost;

    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();

    public Media() {
        this.id = ++nbMedia;
    }

    public Media(String title) {
        this.id = ++nbMedia;
        this.title = title;
    }

    public Media(String title, String category, float cost) {
        if (cost < 0) throw new IllegalArgumentException("ERROR: Cost cannot be negative!");
        this.id = ++nbMedia;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public Media(int id, String title, String category, float cost) {
        if (cost < 0) throw new IllegalArgumentException("ERROR: Cost cannot be negative!");
        this.id = id;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public float getCost() {
        return cost;
    }

    public boolean isMatch(String title) {
        if (this.title == null || title == null) {
            return false;
        }
        return this.title.toLowerCase().contains(title.toLowerCase());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || !(o instanceof Media)) return false;
        Media other = (Media) o;
        boolean titleEqual = (this.title == null)
                ? (other.title == null)
                : this.title.equals(other.title);
        return titleEqual && Float.compare(this.cost, other.cost) == 0;
    }

    @Override
    public int compareTo(Media other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare Media to null");
        }
        int titleCompare = (this.title == null ? "" : this.title)
                .compareToIgnoreCase(other.title == null ? "" : other.title);
        if (titleCompare != 0) {
            return titleCompare;
        }
        return Float.compare(other.cost, this.cost);
    }

    @Override
    public String toString() {
        return "Media - " + title + " - " + category + ": " + cost + " $";
    }
}