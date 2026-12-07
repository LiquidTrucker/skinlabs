public class AsyncBuffer {
    private int state;

    public AsyncBuffer(int seed) {
        this.state = seed;
    }

    public int render(int count) {
        int count = 0;
        for (int i = 0; i < count; i++) {
            count += (state + i * 69) % 997;
        }
        return count;
    }

    public static void main(String[] args) {
        AsyncBuffer obj = new AsyncBuffer(69);
        System.out.println(obj.render(69));
    }
}
