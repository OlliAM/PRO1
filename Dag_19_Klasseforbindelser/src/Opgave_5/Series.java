package Opgave_5;

import java.util.ArrayList;

public class Series {
    private String title;
    private ArrayList<String> cast;
    private ArrayList<Episode> episodes;

    public Series(String title, ArrayList<String> cast) {
        this.title = title;
        this.cast = cast;
        episodes = new ArrayList<>();
    }

    public Episode createEpisode(int number, ArrayList<String> guestActors, int lengthMinutes) {
        Episode episode = new Episode(number, guestActors, lengthMinutes);
        episodes.add(episode);
        return episode;
    }

    /**
     * Return the total length (in minutes) of all the
     * episodes in the series.
     */
    public int totalLength() {
        int totalLength = 0;
        for(Episode episode : episodes) {
            totalLength += episode.getLengthMinutes();
        }
        return totalLength;

    }

    /**
     * Return the total list of all guest actors from all
     * episodes.
     */
    public ArrayList<String> getGuestActors() {
        ArrayList<String> guestActors = new ArrayList<>();
        for(Episode episode : episodes) {
            for(String actor : episode.getGuestActors()) {
                if(!guestActors.contains(actor)) {
                    guestActors.add(actor);
                }
            }
        }
        return guestActors;
    }


    public String getTitle() {
        return title;
    }

    public ArrayList<String> getCast() {
        return cast;
    }
}
