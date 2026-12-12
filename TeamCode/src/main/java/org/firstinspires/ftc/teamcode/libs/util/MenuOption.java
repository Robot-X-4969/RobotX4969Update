package org.firstinspires.ftc.teamcode.libs.util;

import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;

import java.util.ArrayList;

public final class MenuOption {

    private final String name;

    private final Runnable action;

    private final ArrayList<MenuOption> subOptions;

    public MenuOption(String name, Runnable action) {

        this.name = name;
        this.action = action;
        this.subOptions = null;

    }

    public MenuOption(String name) {

        this.name = name;
        this.action = null;
        this.subOptions = new ArrayList<>();

    }

    public void runAction() {

        assert action != null;
        action.run();

    }

    public ArrayList<MenuOption> getSubOptions() {

        return subOptions;

    }

    public String getName() {

        return name;

    }

    public boolean hasSubOptions() {

        return subOptions != null;

    }

}