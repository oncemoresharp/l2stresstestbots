package fw.game.manager;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPoolExecutorWrapper {

    public static ScheduledThreadPoolExecutor createSingleScheduledExecutor(int corePoolSize) {
        final ScheduledThreadPoolExecutor executor = new ScheduledThreadPoolExecutor(corePoolSize);

        executor.setRejectedExecutionHandler(new RejectedExecutionHandlerImpl());
        executor.setRemoveOnCancelPolicy(true);
        executor.prestartAllCoreThreads();
        executor.scheduleWithFixedDelay(executor::purge, 30L, 30L, TimeUnit.SECONDS);

        return executor;
    }
}
