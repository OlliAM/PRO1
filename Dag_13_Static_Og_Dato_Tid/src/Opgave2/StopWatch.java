package Opgave2;

import java.time.Duration;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class StopWatch {
    private LocalTime startTime;
    private LocalTime endTime;

    public StopWatch() {

    }

    public void start() {
        startTime = LocalTime.now();
    }

    public void stop() {
        endTime = LocalTime.now();
    }

    public String elapsedTime() {
        return "Time elapsed: " + Duration.between(startTime,endTime).toSecondsPart() + "." +
                Duration.between(startTime,endTime).toMillisPart();
    }
}
