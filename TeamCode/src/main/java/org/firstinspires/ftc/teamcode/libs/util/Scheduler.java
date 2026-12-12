package org.firstinspires.ftc.teamcode.libs.util;

import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;

import java.util.HashMap;
import java.util.Iterator;

public final class Scheduler {

    private final HashMap<String, Event> eventMap;
    private final BaseOpMode opMode;

    public Scheduler(BaseOpMode opMode) {

        this.eventMap = new HashMap<>();
        this.opMode = opMode;

    }

    public void pollEvents() {

        Iterator<Event> iterator = eventMap.values().iterator();

        while (iterator.hasNext()) {

            Event event = iterator.next();

            if (event.isCancelled()) {

                iterator.remove();
                continue;

            }

            if (!event.getTimer().isTimerDone()) {

                continue;

            }

            event.run();

            if(opMode.isInDebugMode()){

                opMode.logData(new LogEntry(LogEntry.EntryType.INFO, " event " + event.getID() + " has been executed", null));

            }

            if (event.isRepeating()) {

                event.getTimer().reset();
                event.getTimer().start();

            } else {

                iterator.remove();

            }

        }

    }

    public void scheduleEvent(String id, long millis, Runnable action, boolean repeating) {

        if (eventMap.get(id) == null) {

            eventMap.put(id, new Event(id, millis, action, repeating));

        } else {

            opMode.logData(new LogEntry(LogEntry.EntryType.WARNING, " in " + Scheduler.class.getName() + ": failed to schedule event " + id + " because it already exists", null));

        }

    }

    public void scheduleEvent(String id, long millis, Runnable action) {scheduleEvent(id, millis, action, false);}

    public void cancelEvent(String id) {

        Event event = eventMap.get(id);

        if (event != null) {

            event.cancel();

        } else {

            opMode.logData(new LogEntry(LogEntry.EntryType.WARNING, " in " + Scheduler.class.getName() + ": failed to cancel event " + id + " because it does not exist", null));

        }

    }

}