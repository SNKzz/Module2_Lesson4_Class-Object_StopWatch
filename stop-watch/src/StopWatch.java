
public class StopWatch {
    private long start_time;
    private long end_time;

    public StopWatch() {
    }

    public long get_start_time() {
        return this.start_time;
    }

    public long get_end_time() {
        return this.end_time;
    }

    public void start() {
        this.start_time = System.currentTimeMillis();
    }

    public void stop() {
        this.end_time = System.currentTimeMillis();
    }

    public void get_elapsed_time() {
        long milisecond = end_time - start_time;
        System.out.println(
                "=> Thời gian thực thi của hệ thống: " + milisecond + " miliseconds.");
    }
}
