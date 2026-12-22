package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public class MediaComparatorByTitleCost implements Comparator<Media> {
    @Override
    public int compare(Media o1, Media o2) {
        return Comparator.comparing(Media::getTitle, Comparator.nullsLast(String::compareTo))
                .thenComparing(Comparator.comparing(Media::getCost).reversed())
                .compare(o1, o2);
    }
}