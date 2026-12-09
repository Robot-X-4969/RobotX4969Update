package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.SingleTurret.modules;

import org.firstinspires.ftc.teamcode.libs.components.MotorWrapper;
import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;
import org.firstinspires.ftc.teamcode.libs.core.Module;
import org.firstinspires.ftc.teamcode.libs.util.LogEntry;
import org.firstinspires.ftc.teamcode.libs.util.MotorPIDFController;

public class PrototypeTurret extends Module {

    private final MotorWrapper motor1;

    private double targetRPM;


    private MotorPIDFController pidf;

    public PrototypeTurret(BaseOpMode opMode){

        super(opMode);

        motor1 = new MotorWrapper(opMode, "motor1", 28.0);

        pidf = new MotorPIDFController(opMode, 0.02, 0.0, 0.0, 0.049, 0.0002);


    }

    @Override
    protected void init() {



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

        if(opMode.getDriverStation().getGamepad1().getLeftStickY() < 0.0){

            targetRPM += 10;

            if(targetRPM > 5800){

                targetRPM = 5800;

            }

        }
        if(opMode.getDriverStation().getGamepad1().getLeftStickY() > 0.0){

            targetRPM -= 10;

            if(targetRPM < 0.0){

                targetRPM= 0.0;

            }

        }

    }


    @Override
    protected void loop() {

        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, "" + motor1.getRPM(), "RPM:"));
        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, "" + targetRPM, "targetRPM:"));

        pidf.setTargetValue(targetRPM, motor1.getRPM());
        motor1.setPower(pidf.calculateOutput(motor1.getRPM()) * opMode.getVoltageCompensation());

    }

    @Override
    protected void stop() {

        motor1.setPower(0.0);

    }

}
