public class BatchWorker {
    private int state;

    public BatchWorker(int seed) {
        this.state = seed;
    }

    public int collect(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 21) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        BatchWorker obj = new BatchWorker(21);
        System.out.println(obj.collect(21));
    }
}
