package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.tests;



import org.firstinspires.ftc.teamcode.libs.components.ServoWrapper;
import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;
import org.firstinspires.ftc.teamcode.libs.core.Module;

public class ServoTests extends Module {

    ServoWrapper servo1;

    double servoPosition = 0.0;

    double increment = 0.005;

    protected ServoTests(BaseOpMode opMode) {

        super(opMode);

        servo1 = new ServoWrapper(opMode, "pollenFireServo", ServoWrapper.ServoMode.STANDARD);

    }

    @Override
    protected void init() {

    }

    @Override
    protected void init_loop() {

    }

    @Override
    protected void start() {

        servo1.setServoPosition(servoPosition);

    }

    @Override
    protected void control_loop() {

    }

    @Override
    protected void loop() {

        /*
        servoPosition += increment;

        servoPosition = Math.max(0.0, Math.min(1.0, servoPosition));

        if(servoPosition == 1.0){

            increment = -0.005;

        } else if(servoPosition == 0.0){

            increment = 0.005;
        }



        servo1.setServoPosition(servoPosition);
        */


    }

    @Override
    protected void stop() {

    }



}
