package Opgave_3;

import java.util.ArrayList;

/**
 * Represents a swimmer, including their name, club, year group, lap times, and training plan.
 */
public class Swimmer {
    private String name;
    private String club;
    private int yearGroup;
    private ArrayList<Double> lapTimes;
    private TrainingPlan plan;

    /**
     * Constructs a new swimmer with the specified name, year group, lap times, and club.
     *
     * @param name      the name of the swimmer
     * @param yearGroup the year group (e.g. birth year)
     * @param lapTimes  the swimmer's list of lap times
     * @param club      the swimmer's club affiliation
     */
    public Swimmer(String name, int yearGroup, ArrayList<Double> lapTimes, String club) {
        this.name = name;
        this.yearGroup = yearGroup;
        this.lapTimes = lapTimes;
        this.club = club;
    }

    /**
     * Assigns a training plan to the swimmer and manages mutual references.
     *
     * @param newPlan the training plan to assign
     */
    public void setTrainingPlan(TrainingPlan newPlan) {
        if (plan != newPlan) {
            if (plan != null) {
                plan.removeSwimmer(this);
            }
            plan = newPlan;
            if (plan != null) {
                plan.addSwimmer(this);
            }
        }
    }

    /**
     * Returns the swimmer's current training plan.
     *
     * @return the training plan
     */
    public TrainingPlan getTrainingPlan() {
        return plan;
    }

    /**
     * Calculates the total number of training hours per week based on the training plan.
     *
     * @return the total weekly training hours
     */
    public int allTrainingHours() {
        if (plan != null) {
            return plan.getWeeklyStrengthHours() + plan.getWeeklyWaterHours();
        }
        return 0;
    }

    /**
     * Returns the swimmer's name.
     *
     * @return the name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the swimmer's year group.
     *
     * @return the year group
     */
    public int getYearGroup() {
        return this.yearGroup;
    }

    /**
     * Returns the name of the swimmer's club.
     *
     * @return the club name
     */
    public String getClub() {
        return this.club;
    }

    /**
     * Sets the swimmer's club.
     *
     * @param club the new club name
     */
    public void setClub(String club) {
        this.club = club;
    }

    /**
     * Finds and returns the best (fastest) lap time from the swimmer's lap times.
     *
     * @return the best lap time
     */
    public double bestLapTime() {
        double best = Double.MAX_VALUE;
        for (double time : lapTimes) {
            if (best > time) {
                best = time;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        return name;
    }
}
