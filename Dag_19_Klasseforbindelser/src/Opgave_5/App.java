package Opgave_5;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        // Creating the main cast for the series
        ArrayList<String> mainCast = new ArrayList<>();
        mainCast.add("Actor A");
        mainCast.add("Actor B");
        mainCast.add("Actor C");

        // Creating a series
        Series mySeries = new Series("My Favorite Show", mainCast);

        // Creating guest actors for episodes
        ArrayList<String> guestActors1 = new ArrayList<>();
        guestActors1.add("Guest Star X");
        guestActors1.add("Guest Star Y");

        ArrayList<String> guestActors2 = new ArrayList<>();
        guestActors2.add("Guest Star X");
        guestActors2.add("Guest Star Z");

        // Creating episodes
        Episode episode1 = mySeries.createEpisode(1, guestActors1, 45);
        Episode episode2 = mySeries.createEpisode(2, guestActors2, 50);

        // Displaying series details
        System.out.println("Series Title: " + mySeries.getTitle());
        System.out.println("Main Cast: " + mySeries.getCast());
        System.out.println("Total Series Length: " + mySeries.totalLength() + " minutes");

        // Displaying guest actors across all episodes
        System.out.println("Guest Actors: " + mySeries.getGuestActors());

        // Removing an episode and checking updated details
        mySeries.removeEpisode(episode1);
        System.out.println("Total Series Length after removing episode 1: " + mySeries.totalLength() + " minutes");
        System.out.println("Guest Actors after removing episode 1: " + mySeries.getGuestActors());
    }
}

