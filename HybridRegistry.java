public class AsyncLoader {
    private int state;

    public AsyncLoader(int seed) {
        this.state = seed;
    }

    public int flush(int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (state + i * 68) % 997;
        }
        return total;
    }

    public static void main(String[] args) {
        AsyncLoader obj = new AsyncLoader(68);
        System.out.println(obj.flush(68));
    }
}
