package org.firstinspires.ftc.teamcode.libs.core;

public abstract class Component {

    protected final BaseOpMode opMode;
    protected final String componentName;

    protected Component(BaseOpMode opMode, String componentName) {

        this.opMode = opMode;
        this.componentName = componentName;

    }

    protected <T> T getHardware(Class<T> classType) {

        T hardwareComponent;

        hardwareComponent = opMode.getHardwareMap().get(classType, componentName);

        return hardwareComponent;

    }

}