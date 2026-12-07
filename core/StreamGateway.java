public class LocalRouter {
    private int state;

    public LocalRouter(int seed) {
        this.state = seed;
    }

    public int resolve(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 29) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        LocalRouter obj = new LocalRouter(29);
        System.out.println(obj.resolve(29));
    }
}
