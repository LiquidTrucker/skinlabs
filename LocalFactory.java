public class CoreEngine {
    private int state;

    public CoreEngine(int seed) {
        this.state = seed;
    }

    public int compute(int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (state + i * 89) % 997;
        }
        return total;
    }

    public static void main(String[] args) {
        CoreEngine obj = new CoreEngine(89);
        System.out.println(obj.compute(89));
    }
}
