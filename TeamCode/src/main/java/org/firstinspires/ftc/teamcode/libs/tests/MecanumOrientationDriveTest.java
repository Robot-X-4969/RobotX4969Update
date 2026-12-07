package org.firstinspires.ftc.teamcode.libs.tests;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.libs.core.RobotTeleOp;
import org.firstinspires.ftc.teamcode.libs.drive.MecanumDrive;
import org.firstinspires.ftc.teamcode.libs.util.DriverMenu;
import org.firstinspires.ftc.teamcode.libs.util.MenuBuilder;

public class MecanumOrientationDriveTest extends RobotTeleOp {

    @Override
    public DriverMenu initDriverMenu() {
        return MenuBuilder.createMenu(this)
                .addSubMenu("Starting Position")
                .addAction("Red Option 1", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(90.0);
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.RADIANS, Math.PI / 2 ));

                })
                .addAction("Red Option 2", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(90.0);
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.RADIANS, Math.PI / 2 ));

                })
                .addAction("Blue Option 1", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(-90.0);
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.RADIANS, -Math.PI / 2 ));

                })
                .addAction("Blue Option 2", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(-90.0);
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.RADIANS, -Math.PI / 2 ));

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
