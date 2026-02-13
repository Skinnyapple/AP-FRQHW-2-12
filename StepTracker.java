
/**
 * This question involves the implementation of a fitness tracking system
 * that is represented by the StepTracker class. A StepTracker object is
 * created with a parameter that defines the minimum number of steps that
 * must be taken for a day to be considered active
 * 
 * The StepTracker class provides a constructor and the following methods:
 * 
 * <ul>
 * <li>addDailySteps, which accumulates information about steps in readings
 * taken once per day</li>
 * <li>activeDays, which returns the number of active days</li>
 * <li>averageSteps, which returns the average number of steps per day,
 * calculated by dividing the total number of steps taken by the number of
 * days tracked</li>
 * </ul>
 *
 * @author The College Board
 * @version 2019
 */
public class StepTracker
{
    private int minSteps;
    private int totalSteps;
    private int totalDays;
    private int activeDays;

    public StepTracker(int min)
    {
        minSteps = min;
        totalSteps = 0;
        totalDays = 0;
        activeDays = 0;
    }

    public void addDailySteps(int steps)
    {
        totalSteps += steps;
        totalDays++;

        if (steps >= minSteps)
        {
            activeDays++;
        }
    }

    public int activeDays()
    {
        return activeDays;
    }

    public double averageSteps()
    {
        if (totalDays == 0)
        {
            return 0.0;
        }

        return (double) totalSteps / totalDays;
    }
}
