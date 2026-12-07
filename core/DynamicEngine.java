public class DynamicSession {
    private int state;

    public DynamicSession(int seed) {
        this.state = seed;
    }

    public int encode(int count) {
        int count = 0;
        for (int i = 0; i < count; i++) {
            count += (state + i * 92) % 997;
        }
        return count;
    }

    public static void main(String[] args) {
        DynamicSession obj = new DynamicSession(92);
        System.out.println(obj.encode(92));
    }
}
