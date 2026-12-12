package org.firstinspires.ftc.teamcode.libs.core;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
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

public abstract class RobotTeleOp extends OpMode implements BaseOpMode {

    protected final DriverStation driverStation;
    protected final Scheduler scheduler;
    protected final Logger logger;
    protected final HashMap<String, Module> modules;
    protected final DriverMenu driverMenu;
    protected final Clock stopwatch;
    protected VoltageSensor voltageSensor;
    protected Pinpoint pinpoint;
    protected double currentVoltage;
    protected double deltaTime;
    protected boolean debugMode;

    protected RobotTeleOp() {

        driverStation = new DriverStation();
        scheduler = new Scheduler(this);
        logger = new Logger(this);
        stopwatch = Clock.asStopwatch();
        deltaTime = 0;
        debugMode = false;
        modules = new HashMap<>();
        driverMenu = initDriverMenu();

    }

    public abstract DriverMenu initDriverMenu();
    public abstract void initModules();

    protected void control_loop() {

        if (driverStation.getGamepad1().getRightStickButton().justPressed()) {

            debugMode = !debugMode;

        }

    }

    @Override
    public void init() {

        voltageSensor = hardwareMap.get(VoltageSensor.class, "Control Hub");

        pinpoint = new Pinpoint(
                this,
                "pinpoint",
                GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD,
                GoBildaPinpointDriver.EncoderDirection.FORWARD,
                GoBildaPinpointDriver.EncoderDirection.FORWARD,
                0.0,
                0.0
        );

        initModules();

        stopwatch.reset();
        stopwatch.start();

        driverStation.getGamepad1().bind(gamepad1);
        driverStation.getGamepad2().bind(gamepad2);

        for (Module module : modules.values()) {

            module.init();

        }

        if(debugMode){

            logger.sendTelemetry();

        }

    }

    @Override
    public void init_loop() {

        deltaTime = stopwatch.getElapsedSecondsTime();
        stopwatch.reset();
        stopwatch.start();
        driverStation.update();
        scheduler.pollEvents();
        currentVoltage = voltageSensor.getVoltage();

        for (Module module : modules.values()) {

            module.init_loop();

        }

        if (driverMenu != null) {

            driverMenu.updateMenu();
            driverMenu.displayMenu();

        }

        if(debugMode){

            logger.sendTelemetry();

        }

    }

    @Override
    public void start() {

        stopwatch.reset();
        stopwatch.start();
        driverStation.update();
        scheduler.pollEvents();

        for (Module module : modules.values()) {

            module.start();

        }

        if(debugMode){

            logger.sendTelemetry();

        }

    }

    @Override
    public void loop() {

        pinpoint.update();
        deltaTime = stopwatch.getElapsedSecondsTime();
        stopwatch.reset();
        stopwatch.start();
        driverStation.update();
        scheduler.pollEvents();
        currentVoltage = voltageSensor.getVoltage();

        control_loop();

        for (Module module : modules.values()) {

            module.control_loop();

        }

        for (Module module : modules.values()) {

            module.loop();

        }

        if(debugMode){

            logger.sendTelemetry();

        }

    }

    @Override
    public void stop() {

        driverStation.update();
        scheduler.pollEvents();

        for (Module module : modules.values()) {

            module.stop();

        }

        if(debugMode){

            logger.sendTelemetry();

        }

    }

    public final void logData(LogEntry logEntry) { logger.logData(logEntry); }
    public final Scheduler getScheduler() { return scheduler; }
    public final DriverStation getDriverStation() { return driverStation; }
    public final Telemetry getTelemetry() { return telemetry;}
    public final HardwareMap getHardwareMap() { return hardwareMap; }
    public final HashMap<String, Module> getModules() { return modules; }
    public final boolean isInDebugMode() { return debugMode; }
    public final double getDeltaTime() { return deltaTime; }
    public final double getVoltageCompensation() { double nominalVoltage = 12.0; return nominalVoltage / currentVoltage; }

}