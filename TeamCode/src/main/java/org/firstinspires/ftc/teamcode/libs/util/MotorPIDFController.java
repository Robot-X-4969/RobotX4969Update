package org.firstinspires.ftc.teamcode.libs.util;

import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;

public final class MotorPIDFController {

    private final BaseOpMode opMode;
    private final double kP;
    private final double kI;
    private final double kD;
    private final double kS;
    private final double kV;
    private double integral;
    private double previousError;
    private double targetVelocity;

    public MotorPIDFController(BaseOpMode opMode, double kP, double kI, double kD, double kS, double kV) {

        this.opMode = opMode;
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
        this.kS = kS;
        this.kV = kV;

        integral = 0;
        previousError = 0;
        targetVelocity = 0;

    }

    public double calculateOutput(double currentVelocity) {

        double error = targetVelocity - currentVelocity;

        integral += error * opMode.getDeltaTime();

        double F = kS * (targetVelocity == 0 ? 0 : 1) + kV * targetVelocity;
        double P = kP * error;
        double I = kI * integral;
        double D = opMode.getDeltaTime() > 0 ? kD * (error - previousError) / opMode.getDeltaTime() : 0;

        if(opMode.isInDebugMode()){
            opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, ""+F, "F: "));
            opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, ""+P, "P: "));
            opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, ""+I, "I: "));
            opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, ""+D, "D: "));

        }
        previousError = error;


        return Math.min(1.0, Math.max((F + P + I + D) * opMode.getVoltageCompensation(), -1.0));

    }

    public void setTargetValue(double targetVelocity, double currentVelocity) {

        this.targetVelocity = targetVelocity;

        previousError = targetVelocity - currentVelocity;

        integral = 0;

    }

}

