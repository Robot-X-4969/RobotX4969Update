package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.libs.components.Pinpoint;
import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;
import org.firstinspires.ftc.teamcode.libs.core.Module;
import org.firstinspires.ftc.teamcode.libs.util.LogEntry;

public final class PinpointUtilityModule extends Module {

    private final Pinpoint pinpoint;

    public PinpointUtilityModule(BaseOpMode opMode) {

        super(opMode);

        pinpoint = new Pinpoint(
                opMode,
                "pinpoint",
                GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD,
                GoBildaPinpointDriver.EncoderDirection.FORWARD,
                GoBildaPinpointDriver.EncoderDirection.FORWARD,
                0.0,
                0.0
        );

    }

    @Override
    protected void init() {}

    @Override
    protected void init_loop() {

        pinpoint.update();

        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, Double.toString(pinpoint.getX(DistanceUnit.CM)), "X: "));
        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, Double.toString(pinpoint.getY(DistanceUnit.CM)), "Z: "));
        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, Double.toString(pinpoint.getHeading(AngleUnit.DEGREES)), "Heading: "));

    }

    @Override
    protected void start() {}

    @Override
    protected void control_loop() {}

    @Override
    protected void loop() {

        pinpoint.update();

        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, Double.toString(pinpoint.getX(DistanceUnit.CM)), "X: "));
        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, Double.toString(pinpoint.getY(DistanceUnit.CM)), "Z: "));
        opMode.logData(new LogEntry(LogEntry.EntryType.DEBUG, Double.toString(pinpoint.getHeading(AngleUnit.DEGREES)), "Heading: "));

    }

    @Override
    protected void stop() {}

    public Pinpoint getPinpoint(){return pinpoint;}

}
