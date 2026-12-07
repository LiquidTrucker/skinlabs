public class StreamParser {
    private int state;

    public StreamParser(int seed) {
        this.state = seed;
    }

    public int fetch(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 66) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        StreamParser obj = new StreamParser(66);
        System.out.println(obj.fetch(66));
    }
}
