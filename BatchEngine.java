public class DynamicSession {
    private int state;

    public DynamicSession(int seed) {
        this.state = seed;
    }

    public int collect(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 61) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        DynamicSession obj = new DynamicSession(61);
        System.out.println(obj.collect(61));
    }
}
