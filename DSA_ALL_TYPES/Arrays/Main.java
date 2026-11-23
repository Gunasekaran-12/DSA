import java.util.*;

class wordSpace {
    String word;
    int sum;

    wordSpace(String word2) {
        this.word = word2;

        int n = word.length();
        for (int i = 0; i < n; i++) {
            char ch = word.charAt(i);
            sum += ch;
        }
    }

    @Override
    public String toString() {
        return word + " " + sum;
    }

};

public class Main {
    public static void main(String args[]) {

        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        wordSpace[] arr = new wordSpace[n];

        for (int i = 0; i < n; i++) {
            String str = s.next();
            arr[i] = new wordSpace(str);
        }

        Arrays.sort(arr, (a, b) ->

            Integer.compare(a.sum, b.sum));

        System.out.println(Arrays.toString(arr));
    }
}