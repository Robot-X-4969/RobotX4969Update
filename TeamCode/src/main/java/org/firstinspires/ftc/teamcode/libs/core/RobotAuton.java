package org.firstinspires.ftc.teamcode.libs.core;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.libs.components.Pinpoint;
import org.firstinspires.ftc.teamcode.libs.util.Clock;
import org.firstinspires.ftc.teamcode.libs.util.DriverMenu;
import org.firstinspires.ftc.teamcode.libs.util.DriverStation;
import org.firstinspires.ftc.teamcode.libs.util.LogEntry;
import org.firstinspires.ftc.teamcode.libs.util.Logger;
import org.firstinspires.ftc.teamcode.libs.util.Scheduler;

import java.util.HashMap;

public abstract class RobotAuton extends OpMode implements BaseOpMode{

    protected final DriverStation driverStation;
    protected final Scheduler scheduler;
    protected final Logger logger;

    protected final HashMap<String, Module> modules;
    protected final DriverMenu driverMenu;
    protected final Clock stopwatch;
    protected VoltageSensor voltageSensor;

    protected Pinpoint pinpoint;
    protected final double nominalVoltage = 12.0;
    protected double currentVoltage;
    protected double deltaTime;
    protected boolean debugMode;




    public final void logData(LogEntry logEntry) {logger.logData(logEntry);}
    public final Scheduler getScheduler() {return scheduler;}
    public final DriverStation getDriverStation() {return driverStation;}
    public final Telemetry getTelemetry() {return telemetry;}
    public final HardwareMap getHardwareMap() {return hardwareMap;}
    public final boolean isInDebugMode() {return debugMode;}

    public final HashMap<String, Module> getModules(){return modules;}
    public final double getDeltaTime() {return deltaTime;}
    public final double getVoltageCompensation() {return nominalVoltage / currentVoltage;}

}
