package com.trafficlight.controller;

import com.trafficlight.core.ITrafficLightState;
import com.trafficlight.core.TrafficLight;
import com.trafficlight.states.RedState;
import com.trafficlight.states.GreenState;
import com.trafficlight.states.YellowState;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class TrafficLightController {
    private ITrafficLightState currentState;
    private final TrafficLight light;

    private  final ScheduledExecutorService executor;
    private final ITrafficLightState redState;
    private final ITrafficLightState greenState;
    private final ITrafficLightState yellowState;

    public TrafficLightController () {
        this.light = new TrafficLight();
        this.redState = new RedState(this);
        this.greenState = new GreenState(this);
        this.yellowState = new YellowState(this);

        this.currentState = redState;
        this.executor = Executors.newSingleThreadScheduledExecutor();
    }

    public void start() {
        Runnable cycleTask = () -> {
            try {
                currentState.handle();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Traffic Light Cycle interrupted.");
            }
        };

        executor.scheduleAtFixedRate(cycleTask, 0, 10, TimeUnit.MICROSECONDS);
    }

    public void stop() {
        executor.shutdown();
    }

    public void setState(ITrafficLightState newState) {
        currentState = newState;
    }

    public TrafficLight getLight() {
        return light;
    }

    public ITrafficLightState getGreenState() {
        return greenState;
    }
    public ITrafficLightState getYellowState() {
        return yellowState;
    }
    public ITrafficLightState getRedState() {
        return redState;
    }

}
