
import java.util.*;

class Result {

    static class Node {
        int value;
        int index;

        Node(int value, int index) {
            this.value = value;
            this.index = index;
        }
    }

    public static List<Double> median(List<Integer> a) {
        List<Double> ans = new ArrayList<>();

        Comparator<Node> comparator = (x, y) -> {
            if (x.value != y.value) {
                return Integer.compare(x.value, y.value);
            }
            return Integer.compare(x.index, y.index);
        };

        TreeSet<Node> lower = new TreeSet<>(comparator);
        TreeSet<Node> upper = new TreeSet<>(comparator);

        for (int i = 0; i < a.size(); i++) {
            Node current = new Node(a.get(i), i);

            // Bước 1: Thêm phần tử vào một trong hai cây
            if (lower.isEmpty() ||
                    comparator.compare(current, lower.last()) <= 0) {
                lower.add(current);
            } else {
                upper.add(current);
            }

            // Bước 2: Cân bằng kích thước hai cây
            if (lower.size() > upper.size() + 1) {
                upper.add(lower.pollLast());
            } else if (upper.size() > lower.size()) {
                lower.add(upper.pollFirst());
            }

            // Bước 3: Tính trung vị
            if (lower.size() > upper.size()) {
                ans.add((double) lower.last().value);
            } else {
                double median =
                        ((double) lower.last().value +
                                upper.first().value) / 2.0;

                ans.add(median);
            }
        }

        return ans;
    }


public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        ArrayList<Integer> arr = new ArrayList<>();

        for (int i=0; i<n; i++) {
            arr.add(scanner.nextInt());
        }
        List<Double> ans = median(arr);
        for(int i=0; i< ans.size(); i++) {
            System.out.println(ans.get(i) + " ");
        }
    }
}
