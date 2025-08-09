package app.model;

public class WaterReminder extends Thread {
    private User user;
    private boolean running = true;

    public WaterReminder(User user) {
        this.user = user;
    }

    public void run() {
        try {
            while (running) {
                Thread.sleep(30 * 60 * 1000); // 30 minutes
                System.out.println("💧 Reminder: Time to drink water!");
            }
        } catch (InterruptedException ignored) {}
    }

    public void stopReminder() {
        running = false;
        this.interrupt();
    }
}
