package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.libs.core.RobotTeleOp;
import org.firstinspires.ftc.teamcode.libs.drive.MecanumDrive;
import org.firstinspires.ftc.teamcode.libs.util.DriverMenu;
import org.firstinspires.ftc.teamcode.libs.util.MenuBuilder;
import org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules.Intake;
import org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules.LimelightDetectionModule;
import org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules.NectarTurret;
import org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules.PollenTurret;
import org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules.Turrets;

@TeleOp(name = "DualTurretTeleOp2627", group = "OpModes")
public class DualTurretTeleOp extends RobotTeleOp {

    @Override
    public DriverMenu initDriverMenu() {

        return MenuBuilder.createMenu(this)
                .addSubMenu("Starting Position")
                .addAction("Red Option 1", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(90.0);
                    ((LimelightDetectionModule) modules.get("limelight")).setTeam("Red");
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM,160.665, -33.782, AngleUnit.RADIANS, 0));

                })
                .addAction("Red Option 2", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(90.0);
                    ((LimelightDetectionModule) modules.get("limelight")).setTeam("Red");
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM,  -160.665, -33.782, AngleUnit.RADIANS, Math.PI));

                })
                .addAction("Blue Option 1", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(-90.0);
                    ((LimelightDetectionModule) modules.get("limelight")).setTeam("Blue");
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM,  160.665,-33.782, AngleUnit.RADIANS, 0));

                })
                .addAction("Blue Option 2", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(-90.0);
                    ((LimelightDetectionModule) modules.get("limelight")).setTeam("Blue");
                    pinpoint.setStartingPose(new Pose2D(DistanceUnit.CM, -160.665, 33.782,  AngleUnit.RADIANS, Math.PI));


                })
                .endSubMenu()
                .buildMenu();

    }

    @Override
    public void initModules() {

        MecanumDrive mecanumDrive = new MecanumDrive(this, pinpoint);
        NectarTurret nectarTurret = new NectarTurret(this, pinpoint);
        PollenTurret pollenTurret = new PollenTurret(this, pinpoint);
        Intake intake = new Intake(this);
        LimelightDetectionModule limelightDetectionModule = new LimelightDetectionModule(this);
        Turrets turrets = new Turrets(this, pinpoint);


        modules.put("drive", mecanumDrive);
        modules.put("turrets", turrets);
        modules.put("intake", intake);
        modules.put("limelight", limelightDetectionModule);

    }

    @Override
    public void customLoopFunction() {



    }

}
