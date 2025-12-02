package com.trafficlight.controller;

import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {
            // 1. Create the central controller (Context of the State Pattern)
            TrafficLightController controller = new TrafficLightController();
            System.out.println("Starting Traffic Light Cycle...");

            // 2. Start the cycle process (initiates the background thread)
            controller.start();

            // Keep the main thread alive so the executor service can run in the background
            // The simulation is set to run for 60 seconds here.
            try {
                System.out.println("Simulation running for 60 seconds. Press Ctrl+C to stop sooner.");
                Thread.sleep(TimeUnit.SECONDS.toMillis(60));
            } catch (InterruptedException e) {
                // Clean up resources if the main thread is interrupted
                controller.stop();
                Thread.currentThread().interrupt();
            }

            // 3. Stop the controller's executor service when done
            controller.stop();
            System.out.println("Simulation ended.");
    }
};
