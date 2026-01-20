package com.sugarfit.brahma.scheduler.job;

import com.sugarfit.brahma.common.dao.ExampleDao;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "scheduler.enabled", havingValue = "true", matchIfMissing = true)
public class ExampleScheduledJob {

    private final ExampleDao exampleDao;

    @Value("${scheduler.jobs.example.enabled:true}")
    private boolean exampleJobEnabled;

    @Value("${scheduler.jobs.cleanup.enabled:true}")
    private boolean cleanupJobEnabled;

    @Scheduled(fixedRateString = "${scheduler.jobs.example.fixed-rate:60000}")
    public void executeExampleJob() {
        if (!exampleJobEnabled) {
            log.debug("Example job is disabled, skipping execution");
            return;
        }

        log.info("Starting example scheduled job");
        
        try {
            long successCount = exampleDao.countByStatus("SUCCESS");
            log.info("Current SUCCESS count: {}", successCount);
            
            log.info("Example scheduled job completed successfully");
        } catch (Exception e) {
            log.error("Error executing example scheduled job", e);
        }
    }

    @Scheduled(cron = "${scheduler.jobs.cleanup.cron:0 0 0 * * ?}")
    public void executeCleanupJob() {
        if (!cleanupJobEnabled) {
            log.debug("Cleanup job is disabled, skipping execution");
            return;
        }

        log.info("Starting cleanup scheduled job");
        
        try {
            log.info("Cleanup scheduled job completed successfully");
        } catch (Exception e) {
            log.error("Error executing cleanup scheduled job", e);
        }
    }
}
