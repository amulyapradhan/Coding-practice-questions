package com.indo.string;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;
import java.time.Duration;

class TrainIntervalFilter {
    private String trainName;
    private LocalTime departureTime;

    public TrainIntervalFilter(String trainName, LocalTime departureTime) {
        this.trainName = trainName;
        this.departureTime = departureTime;
    }

    public String getTrainName() {
        return trainName;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    @Override
    public String toString() {
        return "Train{name='" + trainName + "', departureTime=" + departureTime + "}";
    }
}

 public class Train {
    public static void main(String[] args) {
        // List of trains
        List<TrainIntervalFilter> trains = new ArrayList<>();
        trains.add(new TrainIntervalFilter("Train A", LocalTime.of(10, 0)));  // 10:00 AM
        trains.add(new TrainIntervalFilter("Train B", LocalTime.of(10, 20))); // 10:20 AM
        trains.add(new TrainIntervalFilter("Train C", LocalTime.of(10, 50))); // 10:50 AM
        trains.add(new TrainIntervalFilter("Train D", LocalTime.of(11, 30))); // 11:30 AM
        trains.add(new TrainIntervalFilter("Train E", LocalTime.of(12, 0)));  // 12:00 PM

        // Filter trains with interval >= 30 minutes
        System.out.println("Trains with intervals of at least 30 minutes:");
        for (int i = 0; i < trains.size() - 1; i++) {
            TrainIntervalFilter currentTrain = trains.get(i);
            TrainIntervalFilter nextTrain = trains.get(i + 1);

            long interval = Duration.between(currentTrain.getDepartureTime(), nextTrain.getDepartureTime()).toMinutes();
            if (interval >= 30) {
                //System.out.println(currentTrain);
                System.out.println(nextTrain);
                //System.out.println("----");
            }
        }
    }
}

 
 
