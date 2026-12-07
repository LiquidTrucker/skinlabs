public class SmartHandler {
    private int state;

    public SmartHandler(int seed) {
        this.state = seed;
    }

    public int compute(int count) {
        int count = 0;
        for (int i = 0; i < count; i++) {
            count += (state + i * 88) % 997;
        }
        return count;
    }

    public static void main(String[] args) {
        SmartHandler obj = new SmartHandler(88);
        System.out.println(obj.compute(88));
    }
}
