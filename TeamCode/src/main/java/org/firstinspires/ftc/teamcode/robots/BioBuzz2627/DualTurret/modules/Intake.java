package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules;

import org.firstinspires.ftc.teamcode.libs.components.MotorWrapper;
import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;
import org.firstinspires.ftc.teamcode.libs.core.Module;

public class Intake extends Module {

    private MotorWrapper intakeMotor1;
    private MotorWrapper intakeMotor2;

    private boolean intakeActivated;

    public Intake(BaseOpMode opMode) {

        super(opMode);

        intakeMotor1 = new MotorWrapper(opMode, "intakeMotor1", 0.0);
        intakeMotor2 = new MotorWrapper(opMode, "intakeMotor2", 0.0);

    }

    @Override
    protected void init() {


    }

    @Override
    protected void init_loop() {

    }

    @Override
    protected void start() {

    }

    @Override
    protected void control_loop() {

    }

    @Override
    protected void loop() {

        intakeMotor1.setPower(0.25);
        intakeMotor2.setPower(0.25);

    }

    @Override
    protected void stop() {

        intakeMotor1.setPower(0.0);
        intakeMotor2.setPower(0.0);

    }

}
