package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.SingleTurret.modules;

import org.firstinspires.ftc.teamcode.libs.components.MotorWrapper;
import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;
import org.firstinspires.ftc.teamcode.libs.core.Module;
import org.firstinspires.ftc.teamcode.libs.util.LogEntry;
import org.firstinspires.ftc.teamcode.libs.util.MotorPIDFController;

public class PrototypeTurret extends Module {

    private final MotorWrapper motor1;
    private final MotorWrapper motor2;

    private final MotorPIDFController pidf;

    private double targetRPM = 0.0;

    public PrototypeTurret(BaseOpMode opMode){

        super(opMode);

        motor1 = new MotorWrapper(opMode, "motor1", 28.0);
        motor2 = new MotorWrapper(opMode, "motor2", 28.0);
        pidf = new MotorPIDFController(opMode, 0.001, 0.0, 0.0, 0.0348, 0.0002);

    }

    @Override
    protected void init() {

        motor1.setReverse(true);

        motor1.setPower(0.0);
        motor2.setPower(0.0);

    }

    @Override
    protected void init_loop() {

    }

    @Override
    protected void start() {

    }

    @Override
    protected void control_loop() {

        if(opMode.getDriverStation().getGamepad1().getLeftStickY() < 0.0){

            targetRPM += 10;

            if(targetRPM > 3700){

                targetRPM = 3700.0;

            }

        }
        if(opMode.getDriverStation().getGamepad1().getLeftStickY() > 0.0){

            targetRPM -= 10;

            if(targetRPM < 0.0){

                targetRPM = 0.0;

            }

        }

    }


    @Override
    protected void loop() {

        pidf.setTargetValue(targetRPM, motor1.getRPM());

        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG,"" + motor1.getRPM(), "RPM: "));

        double output = pidf.calculateOutput(motor1.getRPM()) * opMode.getVoltageCompensation();
        motor1.setPower(output);
        motor2.setPower(output);

    }

    @Override
    protected void stop() {

        motor1.setPower(0.0);
        motor2.setPower(0.0);

    }

}
