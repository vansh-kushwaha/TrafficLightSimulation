package com.trafficlight.states;

import com.trafficlight.controller.TrafficLightController;
import com.trafficlight.core.AbstracctTrafficLightState;
import com.trafficlight.core.ITrafficLightState;
import com.trafficlight.core.LightColor;

public class RedState extends AbstracctTrafficLightState implements ITrafficLightState {
    private static final int DURATION = 7;

    public RedState(TrafficLightController controller) {
        super(controller);
    }

    @Override
    public void handle() throws InterruptedException {
        // 1. Action: Command the light component to change color/set timer
        controller.getLight().changeColor(LightColor.RED, DURATION);

        // 2. Wait Loop
        for (int t = DURATION; t > 0; t--) {
            controller.getLight().displayTime(t);
            Thread.sleep(1000);
        }

        // 3. Transition: Complete the cycle by changing the state back to Green
        controller.setState(controller.getGreenState());
        System.out.println("\n*** Transitioning to GREEN... ***");
    }
}
