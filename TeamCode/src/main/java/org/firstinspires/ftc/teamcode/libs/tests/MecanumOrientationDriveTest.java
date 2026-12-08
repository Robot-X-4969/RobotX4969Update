package org.firstinspires.ftc.teamcode.libs.tests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.libs.core.RobotTeleOp;
import org.firstinspires.ftc.teamcode.libs.drive.MecanumDrive;
import org.firstinspires.ftc.teamcode.libs.util.DriverMenu;
import org.firstinspires.ftc.teamcode.libs.util.MenuBuilder;

@TeleOp(name = "OrientTest", group ="tests")
public class MecanumOrientationDriveTest extends RobotTeleOp {

    @Override
    public DriverMenu initDriverMenu() {
        return MenuBuilder.createMenu(this)
                .addSubMenu("Starting Position")
                .addAction("Red Option 1", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(Math.PI/2.0);
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.RADIANS, -Math.PI / 2.0));

                })
                .addAction("Red Option 2", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(Math.PI/2.0);
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.RADIANS, -Math.PI / 2.0 ));

                })
                .addAction("Blue Option 1", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(-Math.PI/2.0);
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.RADIANS, Math.PI / 2.0 ));

                })
                .addAction("Blue Option 2", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(-Math.PI/2.0);
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.RADIANS, Math.PI / 2.0 ));

                })
                .endSubMenu()
                .buildMenu();
    }

    @Override
    public void initModules() {

        modules.put("drive", new MecanumDrive(this, pinpoint));

    }

    @Override
    public void customLoopFunction() {

    }



}
