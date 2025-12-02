package com.trafficlight.core;

import com.trafficlight.controller.TrafficLightController;

public class AbstracctTrafficLightState {
    protected final TrafficLightController controller;

    public AbstracctTrafficLightState(TrafficLightController controller) {
        this.controller = controller;
    }
}
