package taskplan;

/**
 * Simple task model.
 */
public class Task {
    private String name;
    private String priority;
    private boolean completed;

    public Task(String name, String priority) {
        this.name = name;
        this.priority = priority;
        this.completed = false;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    @Override
    public String toString() {
        return name + (completed ? " ✔" : "");
    }
}
