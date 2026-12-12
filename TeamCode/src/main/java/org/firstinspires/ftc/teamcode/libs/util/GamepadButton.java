package org.firstinspires.ftc.teamcode.libs.util;

public final class GamepadButton {

    private final Clock clock;
    private boolean lastState;
    private boolean currentState;
    private double timePressed;
    private double timeReleased;

    public GamepadButton() {clock = Clock.asStopwatch();}

    public void update(boolean newState) {

        lastState = currentState;
        currentState = newState;

        updateTimePressedReleased();

    }

    public boolean isPressed() {return currentState;}
    public boolean isReleased() {return !currentState;}
    public boolean justPressed() {return currentState && !lastState;}
    public boolean justReleased() {return lastState && !currentState;}

    public void updateTimePressedReleased(){

        if (justPressed()) {

            timePressed = 0;
            timeReleased = clock.getElapsedSecondsTime();
            clock.reset();
            clock.start();

        } else if (isPressed()){

            timePressed = clock.getElapsedSecondsTime();

        } else if(justReleased()) {

            timeReleased = 0;
            timePressed = clock.getElapsedSecondsTime();
            clock.reset();
            clock.start();

        } else {

            timeReleased = clock.getElapsedSecondsTime();

        }

    }

    public double getTimePressed() {return timePressed;}
    public double getTimeReleased() {return timeReleased;}

}