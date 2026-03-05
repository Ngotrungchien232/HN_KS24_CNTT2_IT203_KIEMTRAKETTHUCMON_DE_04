import java.util.List;
import java.util.Scanner;


public class Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // nhapajj vào số lượng tên cần nhập
        System.out.println("mời bạn nhập vào số lượng tên cần nhập: ");
        int n = sc.nextInt();

        if(n <= 0) {
            System.out.println("Lối: số lượng sinh viên không hợp lệ");
            sc.close();
            return;
        }


        String[] names = new String[n];
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("mời bạn nhập vào tên thứ " + (i + 1) + ": ");
            names[i] = sc.nextLine();
        }

        String namesString = String.join(" ", names);
        String [] split = namesString.split(" ");





        // tìm tên có độ dài lớn nhất có trong mảng
        String longestName = split[0];
        for(int i = 1; i < split.length; i++) {
            if(split[i].length() > longestName.length()) {
                longestName = split[i];
            }
        }

        System.out.println("Longest name: " + longestName);

        // in ra danh sách tên theo thứ tự yêu cầu
        System.out.println("Sorted list: ");
        for (int i = 0; i < split.length; i++) {
            for (int j = i + 1; j < split.length; j++) {
                if (split[i].compareTo(split[j]) > 0) {
                    String temp = split[i];
                    split[i] = split[j];
                    split[j] = temp;
                }
            }
        }
        for (int i = 0; i < split.length; i++) {
            System.out.println(split[i]);
        }

        // đếm số tên có tên bắt đầu bằng chữ "A"
        int countA = 0;
        for (int i = 0; i < split.length; i++) {
            if (split[i].toLowerCase().startsWith("a")) {
                countA++;
            }
        }


        System.out.println("Number of names starting with A: " + countA);


        sc.close();
    }
}


