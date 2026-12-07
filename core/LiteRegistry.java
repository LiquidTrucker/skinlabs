public class BatchController {
    private int state;

    public BatchController(int seed) {
        this.state = seed;
    }

    public int encode(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 42) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        BatchController obj = new BatchController(42);
        System.out.println(obj.encode(42));
    }
}
