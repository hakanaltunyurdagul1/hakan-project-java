package com.taskmanager;

public class TimedTask extends Task {

    private String deadline;

    public TimedTask(String title, String description, String deadline) {
        super(title, description);
        this.deadline = deadline;
    }

    public String getDeadline() {
        return deadline;
    }
}
