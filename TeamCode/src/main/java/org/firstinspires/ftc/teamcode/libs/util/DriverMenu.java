package org.firstinspires.ftc.teamcode.libs.util;

import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;

import java.util.ArrayList;
import java.util.Stack;

public final class DriverMenu {

    private final BaseOpMode opMode;
    private final ArrayList<MenuOption> menuOptions;
    private ArrayList<MenuOption> currentMenu;
    private final Stack<ArrayList<MenuOption>> menus;
    private int currentIndex;
    private int maxItems = 0;

    public DriverMenu(BaseOpMode opMode, ArrayList<MenuOption> menuOptions) {

        this.opMode = opMode;
        this.menuOptions = menuOptions;
        this.currentMenu = menuOptions;
        this.menus = new Stack<>();
        this.currentIndex = 0;

        getMaxMenuItems(menuOptions);

    }

    public void displayMenu() {

        opMode.getTelemetry().addLine("============== DRIVER MENU ==============");

        for (int i = 0; i < currentMenu.size(); i++) {

            MenuOption option = currentMenu.get(i);

            opMode.getTelemetry().addLine(((i == currentIndex) ? ">" : "  ") + option.getName());

        }

        if(currentMenu.size() < maxItems) {

            for (int i = currentMenu.size(); i < maxItems; i++) {

                opMode.getTelemetry().addLine("");

            }

        }

    }

    public void updateMenu() {

        if (opMode.getDriverStation().getGamepad1().getDpadDown().justPressed()) {

            currentIndex++;

            if (currentIndex > currentMenu.size() - 1) {
                currentIndex = currentMenu.size() - 1;
            }

        } else if (opMode.getDriverStation().getGamepad1().getDpadUp().justPressed()) {

            currentIndex--;

            if (currentIndex < 0) {
                currentIndex = 0;
            }

        } else if (opMode.getDriverStation().getGamepad1().getA().justPressed()) {

            MenuOption selectedOption = currentMenu.get(currentIndex);

            if (selectedOption.hasSubOptions()) {

                menus.push(currentMenu);

                currentMenu = selectedOption.getSubOptions();

                currentIndex = 0;

            } else {

                selectedOption.runAction();

            }

        } else if (opMode.getDriverStation().getGamepad1().getB().justPressed()) {

            currentMenu = menus.isEmpty() ? menuOptions : menus.pop();

            currentIndex = 0;

        }

    }

    private void getMaxMenuItems(ArrayList<MenuOption> menu) {

        if (menu.size() > maxItems) {

            maxItems = menu.size();

        }

        for (MenuOption option : menu) {

            if (option.hasSubOptions()) {

                getMaxMenuItems(option.getSubOptions());

            }

        }

    }

}