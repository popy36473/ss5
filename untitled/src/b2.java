public class b2 {
    public static void main(String[] args) {
        int n = 1_000_000;

        long start = System.currentTimeMillis();
        String s = "Hello";
        for (int i = 0; i < n; i++) {
            s += " World";
        }
        long timeString = System.currentTimeMillis() - start;

        start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("Hello");
        for (int i = 0; i < n; i++) {
            sb.append(" World");
        }
        long timeBuilder = System.currentTimeMillis() - start;

        start = System.currentTimeMillis();
        StringBuffer sf = new StringBuffer("Hello");
        for (int i = 0; i < n; i++) {
            sf.append(" World");
        }
        long timeBuffer = System.currentTimeMillis() - start;

        System.out.println("String: " + timeString + " ms");
        System.out.println("StringBuilder: " + timeBuilder + " ms");
        System.out.println("StringBuffer: " + timeBuffer + " ms");
    }
}