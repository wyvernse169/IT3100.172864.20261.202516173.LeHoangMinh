package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public class MediaComparatorByCostTitle implements Comparator<Media> {
    @Override
    public int compare(Media o1, Media o2) {
        return Comparator.comparing(Media::getCost).reversed()
                .thenComparing(Media::getTitle, Comparator.nullsLast(String::compareTo))
                .compare(o1, o2);
    }
}