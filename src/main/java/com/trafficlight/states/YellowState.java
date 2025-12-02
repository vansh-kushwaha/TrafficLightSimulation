package com.trafficlight.states;

import com.trafficlight.controller.TrafficLightController;
import com.trafficlight.core.AbstracctTrafficLightState;
import com.trafficlight.core.ITrafficLightState;
import com.trafficlight.core.LightColor;

public class YellowState  extends AbstracctTrafficLightState implements ITrafficLightState {

    private static final int duration = 3;

    public YellowState(TrafficLightController controller) {
        super(controller);
    }

    @Override
    public void handle() throws InterruptedException {
        controller.getLight().changeColor(LightColor.YELLOW, duration);
        for(int t = duration; t > 0; t--) {
            controller.getLight().displayTime(t);
            Thread.sleep(1000);
        }
        controller.setState(controller.getRedState());
        System.out.println("\n*** Transitioning to Red... ***");
    }
}
