package pl.adeks.casinoplugin.command;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
public @interface CommandInfo {
    String name();
    String usage();
    String description();
    String permission();
    boolean onlyPlayer();
    String[] aliases();
}
