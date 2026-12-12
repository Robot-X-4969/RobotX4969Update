package org.firstinspires.ftc.teamcode.libs.util;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;

import java.util.ArrayList;

public final class MenuBuilder {

    private final BaseOpMode opMode;
    private final MenuBuilder parent;
    private final String optionName;
    private final Runnable action;
    private final ArrayList<MenuBuilder> builders;

    public MenuBuilder(BaseOpMode opMode, String optionName, Runnable action, MenuBuilder parent) {

        this.opMode = opMode;
        this.parent = parent;
        this.optionName = optionName;
        this.action = action;
        this.builders = null;

    }

    public MenuBuilder(BaseOpMode opMode, String optionName, MenuBuilder parent) {

        this.opMode = opMode;
        this.parent = parent;
        this.optionName = optionName;
        this.action = null;
        this.builders = new ArrayList<>();

    }

    public static MenuBuilder createMenu(BaseOpMode opMode) {

        return new MenuBuilder(opMode, "Root Menu", null);

    }

    public MenuBuilder addAction(String optionName, Runnable action) {

        MenuBuilder menuAction = new MenuBuilder(opMode, optionName, action, this);
        assert builders != null;
        builders.add(menuAction);
        return this;

    }

    public MenuBuilder addSubMenu(String optionName) {

        MenuBuilder subMenu = new MenuBuilder(opMode, optionName, this);
        assert builders != null;
        builders.add(subMenu);
        return subMenu;

    }

    public MenuBuilder endSubMenu() {

        if (isSubMenu() && parent != null) {

            return parent;

        }

        return this;

    }

    public DriverMenu buildMenu() {

        if (parent == null) {

            return new DriverMenu(opMode, this.compile());

        }

        return new DriverMenu(opMode, new ArrayList<>());

    }

    public ArrayList<MenuOption> compile() {

        ArrayList<MenuOption> compiledOptions = new ArrayList<>();

        assert this.builders != null;
        for (MenuBuilder builder : this.builders) {

            if (builder.isSubMenu()) {

                MenuOption subMenuOption = new MenuOption(builder.optionName);
                ArrayList<MenuOption> subMenuOptions = builder.compile();

                assert subMenuOption.getSubOptions() != null;
                subMenuOption.getSubOptions().addAll(subMenuOptions);
                compiledOptions.add(subMenuOption);

            } else {

                compiledOptions.add(new MenuOption(builder.optionName, builder.action));

            }

        }

        return compiledOptions;
    }

    public boolean isSubMenu() {
        return builders != null;
    }

}