import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;

public class MissingNumber {
    static ArrayList<Integer> hashTables (ArrayList<Integer> A, ArrayList<Integer> B) {
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i : A ) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        for (int i: B) {
            int count = map.getOrDefault(i, 0);

            if (count > 0) {
                map.put(i, map.get(i)-1);
            } else if (count == 0) {
                ans.add(i);
                map.put(i, -1);
            }
        }
        Collections.sort(ans);
        return ans;
    }

    static ArrayList<Integer> sorting(ArrayList<Integer> A, ArrayList<Integer> B) {
        ArrayList<Integer> ans = new ArrayList<>();
        Collections.sort(A);
        Collections.sort(B);

        int j = 0;
        int i = 0;

        while (j < B.size()) {

            if (i < A.size() && A.get(i).equals(B.get(j))) {
                i++;
                j++;
            }
            else if (i < A.size() && A.get(i) < B.get(j)) {
                i++;
            }
            else {
                if (ans.isEmpty() ||
                        !ans.get(ans.size() - 1).equals(B.get(j))) {
                    ans.add(B.get(j));
                }
                j++;
            }
        }

        return ans;
    }

    static ArrayList<Integer> counting (ArrayList<Integer> A, ArrayList<Integer> B) {
        ArrayList<Integer> ans = new ArrayList<>();

        int max = B.get(0);
        for (int i : B) {
            max = Math.max(i, max);
        }
        ArrayList<Integer> count = new ArrayList<>(Collections.nCopies(max + 1, 0));

        for (int i: A) {
            count.set(i, count.get(i)+1);
        }

        for (int i: B) {
            if (count.get(i) > 0) {
                count.set(i, count.get(i)-1);
            } else if (count.get(i) == 0) {
                count.set(i, -1);
                ans.add(i);
            }
        }
        Collections.sort(ans);
        return ans;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> A = new ArrayList<>();
        ArrayList<Integer> B = new ArrayList<>();

        int nA = scanner.nextInt();
        for (int i=0; i<nA; i++) {
            A.add(scanner.nextInt());
        }

        int nB = scanner.nextInt();
        for (int i=0; i<nB; i++) {
            B.add(scanner.nextInt());
        }
//        ArrayList<Integer> ans = hashTables(A, B); Cách 1
//        ArrayList<Integer> ans = sorting(A, B); Cách 2
        ArrayList<Integer> ans = counting(A, B);

        for (int i: ans) {
            System.out.print(i + " ");
        }

    }

}
