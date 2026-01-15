package Opgave_3;

import java.util.ArrayList;

/**
 * Represents a training plan for swimmers, including level, weekly water and strength training hours,
 * and the swimmers associated with the plan.
 */
public class TrainingPlan {
	private Level level;
	private int weeklyWaterHours;
	private int weeklyStrengthHours;
	private ArrayList<Swimmer> swimmers;

	/**
	 * Constructs a training plan with the specified level and weekly training hours.
	 *
	 * @param level               the level of the plan (e.g. A, B, etc.)
	 * @param weeklyWaterHours    the number of weekly water training hours
	 * @param weeklyStrengthHours the number of weekly strength training hours
	 */
	public TrainingPlan(Level level, int weeklyWaterHours, int weeklyStrengthHours) {
		this.level = level;
		this.weeklyWaterHours = weeklyWaterHours;
		this.weeklyStrengthHours = weeklyStrengthHours;
		swimmers = new ArrayList<>();
	}

	/**
	 * Adds a swimmer to this training plan and ensures the plan is assigned to the swimmer.
	 *
	 * @param swimmer the swimmer to add
	 */
	public void addSwimmer(Swimmer swimmer) {
		if (!swimmers.contains(swimmer)) {
			swimmers.add(swimmer);
			swimmer.setTrainingPlan(this);
		}
	}

	/**
	 * Removes a swimmer from the training plan and clears the swimmer's reference to the plan.
	 *
	 * @param swimmer the swimmer to remove
	 */
	public void removeSwimmer(Swimmer swimmer) {
		if (swimmers.contains(swimmer)) {
			swimmers.remove(swimmer);
			swimmer.setTrainingPlan(null);
		}
	}

	/**
	 * Returns the training level of the plan.
	 *
	 * @return the level
	 */
	public Level getLevel() {
		return level;
	}

	/**
	 * Returns the list of swimmers assigned to this training plan.
	 *
	 * @return the list of swimmers
	 */
	public ArrayList<Swimmer> getSwimmers() {
		return swimmers;
	}

	/**
	 * Sets the level of this training plan.
	 *
	 * @param level the new level
	 */
	public void setLevel(Level level) {
		this.level = level;
	}

	/**
	 * Returns the number of weekly strength training hours.
	 *
	 * @return the strength training hours
	 */
	public int getWeeklyStrengthHours() {
		return weeklyStrengthHours;
	}

	/**
	 * Sets the number of weekly strength training hours.
	 *
	 * @param weeklyStrengthHours the new value
	 */
	public void setWeeklyStrengthHours(int weeklyStrengthHours) {
		this.weeklyStrengthHours = weeklyStrengthHours;
	}

	/**
	 * Returns the number of weekly water training hours.
	 *
	 * @return the water training hours
	 */
	public int getWeeklyWaterHours() {
		return weeklyWaterHours;
	}

	/**
	 * Sets the number of weekly water training hours.
	 *
	 * @param weeklyWaterHours the new value
	 */
	public void setWeeklyWaterHours(int weeklyWaterHours) {
		this.weeklyWaterHours = weeklyWaterHours;
	}

	@Override
	public String toString() {
		return "" + level;
	}
}
