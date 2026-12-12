package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.libs.components.Limelight;
import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;
import org.firstinspires.ftc.teamcode.libs.core.Module;
import org.firstinspires.ftc.teamcode.libs.util.LogEntry;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimelightDetectionModule extends Module {

    Limelight limelight;
    HashMap<Integer, ArrayList<Integer>> aprilTagTargets;
    String team;
    int basket;

    public LimelightDetectionModule(BaseOpMode opMode) {

        super(opMode);

        limelight = new Limelight(opMode, "limelight");
        limelight.setPipeline(0);

    }

    @Override
    protected void init() {}

    @Override
    protected void init_loop() {}

    @Override
    protected void start() {

        if(team.equals("Red")){

            aprilTagTargets = new HashMap<>(Map.of(0, new ArrayList<>(List.of(30, 31, 32, 33)), 1, new ArrayList<>(List.of(34, 35, 36, 37))));
            basket = 0;

        } else if (team.equals("Blue")) {

            aprilTagTargets = new HashMap<>(Map.of(0, new ArrayList<>(List.of(38, 39, 40, 41)), 1, new ArrayList<>(List.of(42, 43, 44, 45))));
            basket = 1;

        }

    }

    @Override
    protected void control_loop() {}

    @Override
    protected void loop() {

        limelight.update();

        ArrayList<Integer> aprilTags = limelight.getFiducialData();

        int otherBasket = basket == 0 ? 1 : 0;

        for(int aprilTag : aprilTags){

            if(!aprilTagTargets.get(basket).contains(aprilTag) && aprilTagTargets.get(otherBasket).contains(aprilTag)){

                basket = otherBasket;
                opMode.logData(new LogEntry(LogEntry.EntryType.INFO, "Switched target"));

                break;

            }

        }

    }

    @Override
    protected void stop() {}

    public void setTeam(String team){this.team = team;}

    public Pose2D getTarget() {

        if (team.equals("Red")) {

            if (basket == 0) {

                return new Pose2D(DistanceUnit.CM,  40.386, -34.036, AngleUnit.RADIANS, 0.0);

            } else {

                return new Pose2D(DistanceUnit.CM, -40.386,-34.036,  AngleUnit.RADIANS, 0.0);

            }
        } else if (team.equals("Blue")) {

            if (basket == 0) {

                return new Pose2D(DistanceUnit.CM, 40.386,34.036,  AngleUnit.RADIANS, 0.0);

            } else {

                return new Pose2D(DistanceUnit.CM, -40.386,34.036,  AngleUnit.RADIANS, 0.0);

            }

        }

        return null;

    }

}
