import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // nhập vào n số lượng phần tử cần nhập
        System.out.println("nhập vào n phần tử mong muốn: ");
        int n = sc.nextInt();

        if(n <= 0) {
            System.out.println("Lỗi: số lượng phần tử không hợp lệ: ");
            sc.close();
            return;
        }
        // cho người dùng nhập vào n phần tử
        Map<String, Integer> map = new HashMap<>();
        sc.nextLine();
        // nhập phant tu
        System.out.println("nhập vào " + n + " phần tử cách nhau bởi dấu cách: ");
        String[] elements = sc.nextLine().split(" ");

        for (String element : elements) {
            if (map.containsKey(element)) {
                map.put(element, map.get(element) + 1);
            } else {
                map.put(element, 1);
            }
        }


       // x xuất hiện n lần
        for (String key : map.keySet()) {
            System.out.println(key + "xuất hiện : " + map.get(key) + " lần");

        }

        // tìm phần tử xuất hiện nhiều nhất và in ra phần tử đó cùng với số lần xuất hiện của nó
        int countMax = 0;
        String max = "";
        for (String key : map.keySet()) {
            if (map.get(key) > countMax) {
                countMax = map.get(key);
                max = key;
            }

        }
        System.out.println("số xuất hiện nhiều nhất:  " + max  + " (" + countMax + " )"+ " lần");

        sc.close();
    }
}
