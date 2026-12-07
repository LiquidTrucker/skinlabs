public class FastContext {
    private int state;

    public FastContext(int seed) {
        this.state = seed;
    }

    public int parse(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 69) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        FastContext obj = new FastContext(69);
        System.out.println(obj.parse(69));
    }
}
