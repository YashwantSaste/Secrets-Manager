package com.project.password.manager;

import com.project.password.manager.cli.CLI;
import com.project.password.manager.cli.runtime.CliTheme;
import com.project.password.manager.configuration.application.Configuration;
import com.project.password.manager.exceptions.InvalidAppModeException;
import com.project.password.manager.workspace.Workspace;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import org.apache.logging.log4j.core.config.Configurator;
import org.apache.logging.log4j.core.config.ConfigurationSource;

public class Application {

    public static void main(String[] args) {
        Workspace.getInstance().configureWorkSpace();
        configureLogging();
        if (Configuration.getInstance().cliConfiguration().isEnabled()) {
            CliTheme.initialize();
            CLI.initCLI(args);
        } else {
            throw new InvalidAppModeException("CLI is not enabled for this instance.");
        }
    }

    private static void configureLogging() {
        File workspaceConfig = new File(Workspace.getInstance().getRoot(), "log4j2.xml");
        try {
            if (!workspaceConfig.exists()) {
                try (var resource = Application.class.getClassLoader().getResourceAsStream("log4j2.xml")) {
                    if (resource != null) Files.copy(resource, workspaceConfig.toPath(), StandardCopyOption.REPLACE_EXISTING);
                }
            }
            if (workspaceConfig.exists()) {
                try (var input = Files.newInputStream(workspaceConfig.toPath())) {
                    Configurator.initialize(Application.class.getClassLoader(), new ConfigurationSource(input));
                }
            } else {
                try (var resource = Application.class.getClassLoader().getResourceAsStream("log4j2.xml")) {
                    if (resource != null) Configurator.initialize(Application.class.getClassLoader(), new ConfigurationSource(resource));
                }
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to initialize workspace Log4j configuration", exception);
        }
    }
}
