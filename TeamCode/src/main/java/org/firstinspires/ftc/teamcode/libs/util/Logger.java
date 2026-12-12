package org.firstinspires.ftc.teamcode.libs.util;

import org.firstinspires.ftc.teamcode.libs.core.BaseOpMode;

import java.util.ArrayList;

public final class Logger {

    private final BaseOpMode opMode;
    private final ArrayList<LogEntry> historyLog;
    private final ArrayList<LogEntry> debugLog;

    public Logger(BaseOpMode opMode) {

        this.opMode = opMode;
        this.historyLog = new ArrayList<>();
        this.debugLog = new ArrayList<>();

    }

    public void logData(LogEntry logEntry) {

        if(logEntry.getEntryType() == LogEntry.EntryType.WARNING || logEntry.getEntryType() == LogEntry.EntryType.INFO){

            int MAX_HISTORY_LOG_SIZE = 20;
            if(historyLog.size() >= MAX_HISTORY_LOG_SIZE){

                historyLog.remove(0);

            }

            historyLog.add(logEntry);

        } else {

            debugLog.add(logEntry);

        }

    }

    public void sendTelemetry(){

        if(opMode.isInDebugMode()){

            opMode.getTelemetry().addLine("");
            opMode.getTelemetry().addLine("============== DEBUG LOG ================");

            for (LogEntry logEntry : debugLog) {

                opMode.getTelemetry().addData("[" + logEntry.getEntryType() + "] " + logEntry.getCaption(), logEntry.getMessage());

            }

        }

        if(!historyLog.isEmpty()){

            opMode.getTelemetry().addLine("");
            opMode.getTelemetry().addLine("============== HISTORY LOG ==============");

            for (LogEntry logEntry : historyLog) {

                opMode.getTelemetry().addLine("[" + logEntry.getEntryType() + "] " + logEntry.getMessage());

            }

        }

        opMode.getTelemetry().update();

        debugLog.clear();

    }

}