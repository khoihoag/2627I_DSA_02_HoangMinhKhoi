import java.util.HashSet;
import java.util.Scanner;
import java.util.ArrayList;

public class Pairs {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        ArrayList<Integer> arr = new ArrayList<>();

        for (int i=0; i<n ; i++) {
            arr.add(scanner.nextInt());
        }

        HashSet<Integer> set = new HashSet<>(arr);
        int pairs = 0;
        for (int i : arr){
            if (set.contains(i+k)) pairs += 1;
        }

        System.out.print(pairs);
    }
}
