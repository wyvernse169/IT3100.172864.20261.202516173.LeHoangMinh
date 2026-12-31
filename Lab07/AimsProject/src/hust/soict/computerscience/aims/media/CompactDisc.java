package hust.soict.computerscience.aims.media;

import java.util.ArrayList;
import java.util.List;

import hust.soict.computerscience.aims.exception.PlayerException;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private List<Track> tracks = new ArrayList<Track>();

    public CompactDisc(String title, String category, String artist, String director, float cost) {
        super(title, category, director, cost);
        this.artist = artist;
    }

    public CompactDisc(String title, String category, String artist, float cost) {
        super(title, category, cost);
        this.artist = artist;
    }

    public CompactDisc(int id, String title, String category, String artist, String director, float cost) {
        super(id, title, category, director, 0, cost);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void addTrack(Track track) {
        if (track == null) {
            return;
        }
        if (tracks.contains(track)) {
            System.out.println("Track already exists in CD: " + track.getTitle());
        } else {
            tracks.add(track);
            System.out.println("Track added to CD: " + track.getTitle());
        }
    }

    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
            System.out.println("Track removed from CD: " + track.getTitle());
        } else {
            System.out.println("Track does not exist in CD: " + track.getTitle());
        }
    }

    @Override
    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() > 0) {
            System.out.println("Playing CD: " + this.getTitle());
            System.out.println("Artist: " + this.getArtist());
            System.out.println("CD length: " + this.getLength());
            java.util.Iterator<Track> iter = tracks.iterator();
            Track nextTrack;
            while (iter.hasNext()) {
                nextTrack = iter.next();
                try {
                    nextTrack.play();
                } catch (PlayerException e) {
                    throw e;
                }
            }
        } else {
            System.err.println("ERROR: CD length is non-positive!");
            throw new PlayerException("ERROR: CD length is non-positive!");
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CD - ").append(getTitle())
          .append(" - ").append(getCategory())
          .append(" - ").append(artist)
          .append(" - ").append(getDirector())
          .append(" - ").append(getLength())
          .append(": ").append(getCost()).append(" $");
        if (!tracks.isEmpty()) {
            sb.append("\n   Tracks: ");
            for (int i = 0; i < tracks.size(); i++) {
                sb.append(tracks.get(i).toString());
                if (i < tracks.size() - 1) {
                    sb.append(", ");
                }
            }
        }
        return sb.toString();
    }
}   