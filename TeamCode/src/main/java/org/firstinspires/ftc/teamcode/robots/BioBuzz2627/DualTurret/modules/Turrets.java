package org.firstinspires.ftc.teamcode.robots.BioBuzz2627.DualTurret.modules;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.libs.components.MotorWrapper;
import org.firstinspires.ftc.teamcode.libs.components.Pinpoint;
import org.firstinspires.ftc.teamcode.libs.components.ServoWrapper;
import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;
import org.firstinspires.ftc.teamcode.libs.core.Module;
import org.firstinspires.ftc.teamcode.libs.util.MotorPIDFController;

public class Turrets extends Module {

    private final ServoWrapper nectarTurretServo;
    private final MotorWrapper nectarFlywheelMotor;
    private final ServoWrapper pollenTurretServo;
    private final MotorWrapper pollenFlywheelMotor;
    private final ServoWrapper nectarFireServo;
    private final ServoWrapper pollenFireServo;
    private final Pinpoint pinpoint;
    private final MotorPIDFController pollenpidf;
    private final MotorPIDFController nectarpidf;
    private double lastPosX;
    private double lastPosZ;

    public Turrets(BaseOpMode opMode, Pinpoint pinpoint) {

        super(opMode);

        pollenTurretServo = new ServoWrapper(opMode, "pollenTurretServo", ServoWrapper.ServoMode.STANDARD);
        pollenFlywheelMotor = new MotorWrapper(opMode, "pollenFlywheelMotor", 28);
        nectarTurretServo = new ServoWrapper(opMode, "nectarTurretServo", ServoWrapper.ServoMode.STANDARD);
        nectarFlywheelMotor = new MotorWrapper(opMode, "nectarFlywheelMotor", 28);
        nectarFireServo = new ServoWrapper(opMode, "nectarFireServo", ServoWrapper.ServoMode.STANDARD);
        pollenFireServo = new ServoWrapper(opMode, "pollenFireServo", ServoWrapper.ServoMode.STANDARD);
        pollenpidf = new MotorPIDFController(opMode, 0.0, 0.0, 0.0, 0.185, 0.0);
        nectarpidf = new MotorPIDFController(opMode, 0.0, 0.0, 0.0, 0.09, 0.0);

        this.pinpoint = pinpoint;


    }

    @Override
    protected void init() {

        nectarFlywheelMotor.setMotorMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        pollenFlywheelMotor.setMotorMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        lastPosX = pinpoint.getX(DistanceUnit.CM);
        lastPosZ = pinpoint.getY(DistanceUnit.CM);

        pollenTurretServo.setReversed(true);
        nectarTurretServo.setReversed(true);

    }

    @Override
    protected void init_loop() {

    }

    @Override
    protected void start() {

        pollenTurretServo.setServoPosition(0.5);
        nectarTurretServo.setServoPosition(0.5);

    }

    @Override
    protected void control_loop() {

    }

    @Override
    protected void loop() {
        Pose2D currentTarget = ((LimelightDetectionModule) opMode.getModules().get("limelight")).getTarget();

        double diffX = pinpoint.getX(DistanceUnit.CM) - currentTarget.getX(DistanceUnit.CM);
        double diffZ = pinpoint.getY(DistanceUnit.CM) - currentTarget.getY(DistanceUnit.CM);

        double distance = Math.sqrt(diffX * diffX + diffZ * diffZ);
        double height = 136.17;
        double entryAngle = 0;
        double g = 981.0;

        double staticLaunchAngle =  Math.toRadians(55.13);
        double staticVelocity = (distance / Math.cos(staticLaunchAngle)) * Math.sqrt(g / (2 * (distance * Math.tan(staticLaunchAngle) - height)));

        double velocityS = staticVelocity * Math.cos(staticLaunchAngle);
        double velocityY = staticVelocity * Math.sin(staticLaunchAngle);

        double staticTurretAngle = Math.atan2(diffZ, diffX);

        double velocityX = -velocityS * Math.cos(staticTurretAngle);
        double velocityZ = -velocityS * Math.sin(staticTurretAngle);

        double robotVelocityX = (pinpoint.getX(DistanceUnit.CM) - lastPosX) / opMode.getDeltaTime();
        double robotVelocityZ = (pinpoint.getY(DistanceUnit.CM) - lastPosZ) / opMode.getDeltaTime();

        double adjustedVelocityX = velocityX - robotVelocityX;
        double adjustedVelocityZ = velocityZ - robotVelocityZ;
        double adjustedVelocityS = Math.sqrt(adjustedVelocityX * adjustedVelocityX + adjustedVelocityZ * adjustedVelocityZ);

        double adjustedTurretAngle = Math.atan2(-adjustedVelocityZ, -adjustedVelocityX);

        double adjustedTotalVelocity = Math.sqrt(adjustedVelocityS * adjustedVelocityS + velocityY * velocityY);

        double servoPosition = (0.5 + ((adjustedTurretAngle - pinpoint.getHeading(AngleUnit.RADIANS)) / (2.0 * Math.PI)));

        if(servoPosition > 1.0){

            servoPosition -= 1.0;

        } else if (servoPosition < 0.0){

            servoPosition += 1.0;

        }

        pollenTurretServo.setServoPosition(servoPosition);
        nectarTurretServo.setServoPosition(servoPosition);

        lastPosX = pinpoint.getX(DistanceUnit.CM);
        lastPosZ = pinpoint.getY(DistanceUnit.CM);

        double pollendiameter = 9.6; //cm
        double nectardiameter = 9.6;

        double pollenshooterRPM = 2 * (60 * adjustedTotalVelocity) / (pollendiameter * Math.PI);
        double nectarshooterRPM = 2 * (60 * adjustedTotalVelocity) / (nectardiameter * Math.PI);

        pollenpidf.setTargetValue(pollenshooterRPM, pollenFlywheelMotor.getRPM());
        nectarpidf.setTargetValue(nectarshooterRPM, nectarFlywheelMotor.getRPM());

        double pollenoutput = pollenpidf.calculateOutput(pollenFlywheelMotor.getRPM());
        double nectaroutput = nectarpidf.calculateOutput(nectarFlywheelMotor.getRPM());
        pollenFlywheelMotor.setPower(pollenoutput);
        nectarFlywheelMotor.setPower(nectaroutput);

    }

    @Override
    protected void stop() {

        pollenFlywheelMotor.setPower(0);
        nectarFlywheelMotor.setPower(0);

    }
}
