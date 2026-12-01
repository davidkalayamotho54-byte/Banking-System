package BankingSystem;

import javafx.application.Application;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class BankingLauncher extends Application {

    private ScheduledExecutorService interestScheduler;

    @Override
    public void start(Stage stage) {

        // Keep the existing login screen.
        LogInView loginView = new LogInView();
        loginView.show(stage);
        new LogInController(loginView, stage);

        processInterestSafely();


        interestScheduler = Executors.newSingleThreadScheduledExecutor(runnable -> {
            Thread thread = new Thread(runnable, "interest-scheduler");
            thread.setDaemon(true);
            return thread;
        });

        interestScheduler.scheduleAtFixedRate(
                this::processInterestSafely,
                24,
                24,
                TimeUnit.HOURS
        );
    }

    private void processInterestSafely() {
        try {
            InterestProcessor processor = new InterestProcessor();
            processor.processMonthlyInterest();
            System.out.println("Monthly interest check completed.");
        } catch (SQLException e) {
            System.err.println("Could not process monthly interest.");
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        if (interestScheduler != null) {
            interestScheduler.shutdownNow();
        }
    }
}