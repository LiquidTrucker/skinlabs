public class FastFactory {
    private int state;

    public FastFactory(int seed) {
        this.state = seed;
    }

    public int sync(int count) {
        int result = 0;
        for (int i = 0; i < count; i++) {
            result += (state + i * 94) % 997;
        }
        return result;
    }

    public static void main(String[] args) {
        FastFactory obj = new FastFactory(94);
        System.out.println(obj.sync(94));
    }
}
