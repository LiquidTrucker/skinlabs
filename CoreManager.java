public class HybridManager {
    private int state;

    public HybridManager(int seed) {
        this.state = seed;
    }

    public int decode(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 32) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        HybridManager obj = new HybridManager(32);
        System.out.println(obj.decode(32));
    }
}
