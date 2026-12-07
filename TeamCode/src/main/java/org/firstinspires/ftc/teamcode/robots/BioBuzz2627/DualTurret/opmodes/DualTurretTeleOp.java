package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.opmodes;

import org.firstinspires.ftc.teamcode.libs.components.Limelight;
import org.firstinspires.ftc.teamcode.libs.components.Pinpoint;
import org.firstinspires.ftc.teamcode.libs.core.RobotTeleOp;
import org.firstinspires.ftc.teamcode.libs.drive.MecanumDrive;
import org.firstinspires.ftc.teamcode.libs.util.DriverMenu;
import org.firstinspires.ftc.teamcode.libs.util.MenuBuilder;
import org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules.NectarTurret;
import org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules.PollenTurret;
import org.firstinspires.ftc.teamcode.robots.BioBuzz2627.SingleTurret.modules.Turret;

public class DualTurretTeleOp extends RobotTeleOp {

    Pinpoint pinpoint;
    Limelight limelight;

    @Override
    public DriverMenu initDriverMenu() {

        return MenuBuilder.createMenu(this)
                .addSubMenu("Starting Position")
                .addAction("Red Option 1", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(90.0);

                })
                .addAction("Red Option 2", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(90.0);

                })
                .addAction("Blue Option 1", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(-90.0);

                })
                .addAction("Blue Option 2", () -> {

                    ((MecanumDrive) modules.get("drive")).setDriverOffset(-90.0);

                })
                .endSubMenu()
                .buildMenu();

    }

    @Override
    public void initModules() {

        MecanumDrive mecanumDrive = new MecanumDrive(this, pinpoint);
        NectarTurret nectarTurret = new NectarTurret(this, pinpoint, limelight);
        PollenTurret pollenTurret = new PollenTurret(this, pinpoint, limelight);


        modules.put("drive", mecanumDrive);
        modules.put("nectarTurret", nectarTurret);
        modules.put("pollenTurret", pollenTurret);



    }

    @Override
    public void customLoopFunction() {



    }

}
