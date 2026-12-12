package org.firstinspires.ftc.teamcode.libs.util;

public final class LogEntry {

    public enum EntryType {

        DEBUG,
        WARNING,
        INFO

    }

    private final EntryType entryType;
    private final String message;
    private final String caption;

    public LogEntry(EntryType entryType, String message, String caption) {

        this.entryType = entryType;
        this.message = message;
        this.caption = caption;

    }

    public LogEntry(EntryType entryType, String message) {

        this.entryType = entryType;
        this.message = message;
        this.caption = "n/a";

    }

    public EntryType getEntryType() {return this.entryType;}

    public String getMessage() {return this.message;}

    public String getCaption() {
        return this.caption;
    }

}