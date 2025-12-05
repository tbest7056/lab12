import java.util.Scanner;
public class SimpleAnalyzer {  public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter word: ");
        String word = sc.nextLine();
        int vowels = 0, consonants = 0;
        String vowelsSet = "aeiouAEIOU";
        for (char c : word.toCharArray()) {
            if (Character.isLetter(c)) { if (vowelsSet.indexOf(c) != -1) vowels++; else consonants++;
            }
        }
        String reversed = new StringBuilder(word).reverse().toString();
        System.out.println("vowels: " + vowels);
        System.out.println("consonants: " + consonants);
        System.out.println("reversed: " + reversed);
        sc.close();
    }
}