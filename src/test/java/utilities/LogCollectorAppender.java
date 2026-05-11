package utilities;

import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.appender.AbstractAppender;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.LoggerConfig;
import org.apache.logging.log4j.core.LoggerContext;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Lightweight Log4j2 appender that collects log messages per-thread so tests can attach logs to reports.
 */
public class LogCollectorAppender extends AbstractAppender {

    private static final long serialVersionUID = 1L;

    // ThreadLocal storage for logs per test/thread
    private static final ThreadLocal<List<String>> threadLogs = ThreadLocal.withInitial(ArrayList::new);

    protected LogCollectorAppender(String name) {
        super(name, null, null, false, null);
    }

    @Override
    public void append(LogEvent event) {
        try {
            List<String> list = threadLogs.get();
            if (list != null) {
                String msg = event.getLevel() + " - " + event.getMessage().getFormattedMessage();
                list.add(msg);
            }
        } catch (Exception e) {
            // swallow any logging errors to avoid interfering with tests
        }
    }

    public static void startCollecting() {
        try {
            LoggerContext ctx = (LoggerContext) org.apache.logging.log4j.LogManager.getContext(false);
            Configuration config = ctx.getConfiguration();

            if (config.getAppender("LogCollector") == null) {
                LogCollectorAppender appender = new LogCollectorAppender("LogCollector");
                appender.start();
                config.addAppender(appender);
                for (LoggerConfig lc : config.getLoggers().values()) {
                    lc.addAppender(appender, null, null);
                }
                // also add to root logger
                LoggerConfig root = config.getRootLogger();
                root.addAppender(appender, null, null);
                ctx.updateLoggers();
            }

            // reset thread storage
            threadLogs.set(new ArrayList<>());
        } catch (Exception e) {
            // ignore
        }
    }

    public static List<String> stopAndGetLogs() {
        List<String> logs = new ArrayList<>();
        try {
            List<String> list = threadLogs.get();
            if (list != null) logs.addAll(list);
        } catch (Exception e) {
            // ignore
        } finally {
            threadLogs.remove();
        }
        return logs;
    }
}
