package org.firstinspires.ftc.teamcode.libs.core;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.libs.util.DriverMenu;
import org.firstinspires.ftc.teamcode.libs.util.DriverStation;
import org.firstinspires.ftc.teamcode.libs.util.LogEntry;
import org.firstinspires.ftc.teamcode.libs.util.Scheduler;

import java.util.ArrayList;
import java.util.HashMap;

public interface BaseOpMode {

    void logData(LogEntry logEntry);
    DriverMenu initDriverMenu();
    DriverStation getDriverStation();
    Scheduler getScheduler();
    Telemetry getTelemetry();
    HardwareMap getHardwareMap();
    HashMap<String, Module> getModules();
    void initModules();
    boolean isInDebugMode();
    double getDeltaTime();
    double getVoltageCompensation();

}
