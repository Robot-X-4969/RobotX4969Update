package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.tests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.libs.core.RobotTeleOp;
import org.firstinspires.ftc.teamcode.libs.util.DriverMenu;
import org.firstinspires.ftc.teamcode.libs.util.LogEntry;
import org.firstinspires.ftc.teamcode.libs.util.MenuBuilder;

@TeleOp(name = "limelight", group = "tests")
public class LimeLightSwitchTest extends RobotTeleOp {

    @Override
    public DriverMenu initDriverMenu() {
        return MenuBuilder.createMenu(this)
                .addAction("Red", () -> {
                    ((LimeLightSwitcher) modules.get("limelightSwitchTest")).setTargets("Red");
                    logData(new LogEntry(LogEntry.EntryType.INFO, "Red Selected"));
                })
                .addAction("Blue", () -> {
                    ((LimeLightSwitcher) modules.get("limelightSwitchTest")).setTargets("Blue");
                    logData(new LogEntry(LogEntry.EntryType.INFO, "Blue Selected"));
                })
                .buildMenu();
    }

    @Override
    public void initModules() {

        modules.put("limelightSwitchTest", new LimeLightSwitcher(this, limelight));

    }

    @Override
    public void customLoopFunction() {

    }


}
