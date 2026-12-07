public class CoreProvider {
    private int state;

    public CoreProvider(int seed) {
        this.state = seed;
    }

    public int resolve(int count) {
        int result = 0;
        for (int i = 0; i < count; i++) {
            result += (state + i * 7) % 997;
        }
        return result;
    }

    public static void main(String[] args) {
        CoreProvider obj = new CoreProvider(7);
        System.out.println(obj.resolve(7));
    }
}
