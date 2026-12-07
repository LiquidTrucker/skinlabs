public class HybridManager {
    private int state;

    public HybridManager(int seed) {
        this.state = seed;
    }

    public int parse(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 15) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        HybridManager obj = new HybridManager(15);
        System.out.println(obj.parse(15));
    }
}
