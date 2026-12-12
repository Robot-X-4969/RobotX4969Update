package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.SingleTurret.modules;

import org.firstinspires.ftc.teamcode.libs.components.MotorWrapper;
import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;
import org.firstinspires.ftc.teamcode.libs.core.Module;
import org.firstinspires.ftc.teamcode.libs.util.LogEntry;

public class PrototypeTurret extends Module {

    private static final double POWER_STEP = 0.005;
    private static final double MAX_POWER = 1.0;
    private static final double MIN_POWER = 0.0;

    private final MotorWrapper motor1;
    private double targetPower;

    public PrototypeTurret(BaseOpMode opMode) {
        super(opMode);
        motor1 = new MotorWrapper(opMode, "nectarFlywheelMotor", 28.0);
    }

    @Override
    protected void init() {
        targetPower = 0.0;
        motor1.setPower(0.0);
        motor1.setReverse(true);
    }

    @Override
    protected void init_loop() {

    }

    @Override
    protected void start() {

    }

    @Override
    protected void control_loop() {


        if (opMode.getDriverStation().getGamepad1().getA().justPressed()) {
            targetPower += POWER_STEP;
            if (targetPower > MAX_POWER) {
                targetPower = MAX_POWER;
            }
        } else if (opMode.getDriverStation().getGamepad1().getB().justPressed()) {
            targetPower -= POWER_STEP;
            if (targetPower < MIN_POWER) {
                targetPower = MIN_POWER;
            }
        }
    }

    @Override
    protected void loop() {
        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, "" + targetPower, "power"));
        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, "" + motor1.getRPM(), "RPM"));

        motor1.setPower(targetPower);
    }

    @Override
    protected void stop() {
        targetPower = 0.0;
        motor1.setPower(0.0);
    }
}