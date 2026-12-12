package org.firstinspires.ftc.teamcode.libs.util.PedroPathing;

import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;

public class PedroTuning {

    @Tuner
    public static Procedure mecanumTuner() {

        return new MecanumTuner();

    }

    @Tuner
    public static Procedure tests() {

        return new Tests(hardwareMap -> new Mecanum(hardwareMap, PedroConstants.drivetrainConfig), null, null);

    }

    @Tuner
    public static Procedure pinpointTuner() {

        return new PinpointTuner();

    }

    @Tuner
    public static Procedure foresightTuner() {

        return new ForesightTuner((hardwareMap) -> new PinpointLocalizer(hardwareMap, PedroConstants.localizerConfig), (hardwareMap) -> new Mecanum(hardwareMap, PedroConstants.drivetrainConfig));
    }


}