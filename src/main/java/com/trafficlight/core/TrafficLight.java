package com.trafficlight.core;

public class TrafficLight {
    private LightColor currentColor;

    public void changeColor(LightColor newColor, int duration) {
        this.currentColor = newColor;
        System.out.printf("Color is now %s. Duration: %d seconds.\n", newColor.name(), duration);
    }

    public void displayTime(int secondsRemaining) {
        LightColor color = currentColor != null ? currentColor : LightColor.RED;
        System.out.printf("\r %s countdowns : %d secons left..", color, secondsRemaining);
    }
}
