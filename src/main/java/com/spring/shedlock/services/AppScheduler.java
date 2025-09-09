package com.spring.shedlock.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Component
public class AppScheduler {

    @PersistenceContext
    private EntityManager entityManager;

//    @Scheduled(fixedRate = 5000)
//    @Scheduled(fixedDelay = 5000)
    @Scheduled(cron = "0 0/1 * * * *")
    @SchedulerLock(name = "notification_lock", lockAtLeastFor = "5S", lockAtMostFor = "10M")
    public void sendNotification() throws InterruptedException {
        String id = UUID.randomUUID().toString();
        System.out.println("Executing Task => " + id + " Time : => " + new Date());
        List<Object[]> resultList = entityManager.createNativeQuery("select * from shedlock").getResultList();
        for (Object[] row : resultList) {
            for (Object col : row) {
                System.out.print(col + " ");
            }
            System.out.println();
        }

        Thread.sleep(30000);

        System.out.println("Finished Task => " + id + " Time : => " + new Date());
    }
}
