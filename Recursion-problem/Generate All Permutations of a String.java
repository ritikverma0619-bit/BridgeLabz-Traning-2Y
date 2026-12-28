
public class Main {
    static void permute(String str, String chosen) {
        if (str.isEmpty()) {
            System.out.println(chosen);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            String remaining =
                str.substring(0, i) + str.substring(i + 1);

            permute(remaining, chosen + ch);
        }
    }

    public static void main(String[] args) {
        permute("ABC", "");
    }
}
