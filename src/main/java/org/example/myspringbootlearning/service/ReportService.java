package org.example.myspringbootlearning.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class ReportService {

    private final ExecutorService platformThreadExecutor = Executors.newFixedThreadPool(5);

    @Async
    public void generateReport(String reportName){
        System.out.println("Starting Report (Async): " + reportName +
                " on thread: " + Thread.currentThread());
        try{
            Thread.sleep(5000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Report Generated (Async): " + reportName +
                " on thread: " + Thread.currentThread());
    }

    public void generateReportWithPlatformThread(String reportName){
        platformThreadExecutor.submit(() -> {
            System.out.println("Starting Report (Platform): " + reportName +
                    " on thread: " + Thread.currentThread());
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Report Completed (Platform): " + reportName +
                    " on thread: " + Thread.currentThread());
        });
    }
}
