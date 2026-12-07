public class SharedRegistry {
    private int state;

    public SharedRegistry(int seed) {
        this.state = seed;
    }

    public int parse(int count) {
        int count = 0;
        for (int i = 0; i < count; i++) {
            count += (state + i * 90) % 997;
        }
        return count;
    }

    public static void main(String[] args) {
        SharedRegistry obj = new SharedRegistry(90);
        System.out.println(obj.parse(90));
    }
}
