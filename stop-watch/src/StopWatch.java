
import java.time.Duration;
import java.time.LocalDateTime;

public class StopWatch {
    private LocalDateTime start_time;
    private LocalDateTime end_time;

    public StopWatch() {
    }

    public LocalDateTime get_start_time() {
        return this.start_time;
    }

    public LocalDateTime get_end_time() {
        return this.end_time;
    }

    public void start() {
        this.start_time = LocalDateTime.now();
    }

    public void stop() {
        this.end_time = LocalDateTime.now();
    }

    public void get_elapsed_time() {
        long milisecond = Duration.between(start_time, end_time).toMillis();
        System.out.println(
                "=> Thoi gian thuc thi cua he thong: " + milisecond + " milisecond (~" + Math.round(milisecond / 1000)
                        + "s)");
    }
}
