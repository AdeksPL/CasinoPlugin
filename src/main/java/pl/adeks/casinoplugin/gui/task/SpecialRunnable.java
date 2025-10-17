package pl.adeks.casinoplugin.gui.task;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.scheduler.BukkitTask;

@Getter
@Setter
public class SpecialRunnable {

    private Runnable runnable = null;
    private int taskId = 0;
    private boolean taskNotNull = false;

    public void setTaskId(final int taskId) {
        this.taskId = taskId;
        this.taskNotNull = true;
    }

}
