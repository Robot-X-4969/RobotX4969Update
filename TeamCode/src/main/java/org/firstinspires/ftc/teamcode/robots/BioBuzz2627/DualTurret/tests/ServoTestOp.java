package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.tests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.libs.core.RobotTeleOp;
import org.firstinspires.ftc.teamcode.libs.util.DriverMenu;

@TeleOp(name = "servoTests", group = "tests")
public class ServoTestOp extends RobotTeleOp {
    @Override
    public DriverMenu initDriverMenu() {
        return null;
    }

    @Override
    public void initModules() {

        ServoTests servoTests = new ServoTests(this);

        modules.put("servoTests", servoTests);

    }

    @Override
    public void customLoopFunction() {

    }
}
