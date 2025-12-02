package com.trafficlight.states;

import com.trafficlight.controller.TrafficLightController;
import com.trafficlight.core.AbstracctTrafficLightState;
import com.trafficlight.core.ITrafficLightState;
import com.trafficlight.core.LightColor;

public class GreenState extends AbstracctTrafficLightState implements ITrafficLightState {

    private static int duration = 5;

    public GreenState(TrafficLightController controller) {
        super(controller);
    }

    @Override
    public void handle() throws InterruptedException {
        controller.getLight().changeColor(LightColor.GREEN, duration);
        for(int t = duration; t > 0; t--) {
            controller.getLight().displayTime(t);
            Thread.sleep(1000);
        }
        controller.setState(controller.getYellowState());
        System.out.println("\n*** Transitioning to Yellow... ***");
    }
}
