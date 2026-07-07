package fr.diginamic;

import fr.diginamic.service.AppService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestLogging {
    private static final Logger LOGGER = LoggerFactory.getLogger(TestLogging.class);

    public static void main(String[] args) {
        LOGGER.info("Application démarrée");
        // void AppService app = new AppService().executer("test");
        AppService app = new AppService();
        app.executer("test");
    }
}
