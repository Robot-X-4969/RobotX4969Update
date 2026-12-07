package org.firstinspires.ftc.teamcode.libs.components;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;
import org.firstinspires.ftc.teamcode.libs.core.Component;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * We are oing to use one neural pipeline to maybe detect gam eobjects and othe rrobots a the same time
 * One othe rpipeline for apirl tags
 *
 * Autonoumous ai will switch between pipelines when it needs to.
 */
public final class Limelight extends Component {

    private final Limelight3A limelight;
    private LLResult currentResult;

    public Limelight(BaseOpMode opMode, String componentName) {

        super(opMode, componentName);

        limelight = getHardware(Limelight3A.class);

        if(limelight != null){

            limelight.setPollRateHz(100);
            limelight.start();

        }

    }

    public void update() {

       currentResult = limelight.getLatestResult();

    }


    public ArrayList<Integer> getFiducialData() {

        ArrayList<Integer> ids = new ArrayList<>();

        if(currentResult != null && currentResult.isValid()) {

            List<LLResultTypes.FiducialResult> fiducialResults = currentResult.getFiducialResults();

            if(fiducialResults != null){

                for(LLResultTypes.FiducialResult fiducial : fiducialResults) {

                    ids.add(fiducial.getFiducialId());

                }

            }

        }

        return ids;

    }

    public void setPipeline(int pipeline){

        limelight.pipelineSwitch(pipeline);



    }


}


