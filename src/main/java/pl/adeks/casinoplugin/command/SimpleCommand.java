package pl.adeks.casinoplugin.command;

import lombok.Getter;
import org.bukkit.command.CommandSender;

@Getter
public abstract class SimpleCommand<T extends CommandSender> {

    private final String commandName;
    private final String usage;
    private final String description;
    private final String permission;
    private final boolean onlyPlayer;
    private final String[] aliases;

    public SimpleCommand() {
        final CommandInfo info = this.getClass().getDeclaredAnnotation(CommandInfo.class);
        this.commandName = info.name();
        this.usage = info.usage();
        this.description = info.description();
        this.permission = info.permission();
        this.aliases = info.aliases();
        this.onlyPlayer = info.onlyPlayer();
    }


    public abstract void execute(final T sender, final String[] args);
}
