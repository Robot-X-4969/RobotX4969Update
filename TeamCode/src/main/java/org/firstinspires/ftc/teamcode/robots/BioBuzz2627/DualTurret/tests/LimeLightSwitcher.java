package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.tests;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.libs.components.Limelight;
import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;
import org.firstinspires.ftc.teamcode.libs.core.Module;
import org.firstinspires.ftc.teamcode.libs.util.LogEntry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LimeLightSwitcher extends Module {

    Limelight limelight;

    HashMap<Integer, ArrayList<Integer>> redTargets = new HashMap<>(Map.of(
            0, new ArrayList<>(List.of(30, 31, 32, 33)), 1, new ArrayList<>(List.of(34, 35, 36, 37))
    ));

    HashMap<Integer, ArrayList<Integer>> blueTargets = new HashMap<>(Map.of(
            0, new ArrayList<>(List.of(38, 39, 40, 41)), 1, new ArrayList<>(List.of(42, 43, 44, 45))
    ));

    int group;

    HashMap<Integer, ArrayList<Integer>> targets;

    protected LimeLightSwitcher(BaseOpMode opMode, Limelight limelight) {

        super(opMode);

        this.limelight = limelight;

        limelight.setPipeline(0);

    }

    @Override
    protected void init() {

    }

    @Override
    protected void init_loop() {

    }

    @Override
    protected void start() {

    }

    @Override
    protected void control_loop() {

    }

    @Override
    protected void loop() {

        ArrayList<Integer> aprilTags = limelight.getFiducialData();

        int otherGroup = group == 0 ? 1 : 0;

        for(int aprilTag : aprilTags){

            if(!targets.get(group).contains(aprilTag) && targets.get(otherGroup).contains(aprilTag)){

                group = otherGroup;

                opMode.logData(new LogEntry(LogEntry.EntryType.INFO, "Switched"));

                break;


            }

        }

    }

    @Override
    protected void stop() {

    }

    public void setTargets(String color){

        if(color.equals("Red")){

            targets = redTargets;
            group = 0;

        } else {

            targets = blueTargets;
            group = 1;

        }
    }

}
