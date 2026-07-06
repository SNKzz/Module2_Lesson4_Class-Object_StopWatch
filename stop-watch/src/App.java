public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Thực thi thuật toán Sắp xếp chọn (Selection sorting): ");
        int[] numbers = new int[100000];
        StopWatch stop_watch = new StopWatch();

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = 100000 - i;
        }

        System.out.println("- Giả sử ta có 1 mảng các số integer từ 100000 -> 1");
        System.out.println("- Tiến hành sắp mảng trên theo thứ tự tăng dần....");

        stop_watch.start();
        for (int i = 0; i < numbers.length; i++) {
            int min_index = i;
            for (int j = min_index; j < numbers.length; j++) {
                if (numbers[min_index] > numbers[j]) {
                    min_index = j;
                }
            }

            int tmp = numbers[i];
            numbers[i] = numbers[min_index];
            numbers[min_index] = tmp;
        }
        System.out.println("- Đã sắp xếp tăng dần xong !");

        stop_watch.stop();
        stop_watch.get_elapsed_time();
    }

}
