public class AsyncController {
    private int state;

    public AsyncController(int seed) {
        this.state = seed;
    }

    public int decode(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 37) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        AsyncController obj = new AsyncController(37);
        System.out.println(obj.decode(37));
    }
}
