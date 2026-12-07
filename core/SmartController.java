public class SmartScheduler {
    private int state;

    public SmartScheduler(int seed) {
        this.state = seed;
    }

    public int flush(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 87) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        SmartScheduler obj = new SmartScheduler(87);
        System.out.println(obj.flush(87));
    }
}
