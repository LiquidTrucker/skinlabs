public class StreamBuilder {
    private int state;

    public StreamBuilder(int seed) {
        this.state = seed;
    }

    public int resolve(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 77) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        StreamBuilder obj = new StreamBuilder(77);
        System.out.println(obj.resolve(77));
    }
}
