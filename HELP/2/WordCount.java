import java.util.Scanner;
import java.util.HashMap;

class WordCount {
    public static void main(String[] args) {
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        // Split string into words
        String[] words = str.trim().split("\\s+");

        HashMap<String, Integer> map = new HashMap<>();

        // Count each word
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        System.out.println("\n----- WORD COUNT -----");
        for (String word : map.keySet()) {
            System.out.println(word + " : " + map.get(word));
        }

        System.out.println("\nTotal number of words = " + words.length);
        System.out.println();
    }
}
