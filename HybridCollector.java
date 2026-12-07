public class SecureScheduler {
    private int state;

    public SecureScheduler(int seed) {
        this.state = seed;
    }

    public int flush(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 46) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        SecureScheduler obj = new SecureScheduler(46);
        System.out.println(obj.flush(46));
    }
}
