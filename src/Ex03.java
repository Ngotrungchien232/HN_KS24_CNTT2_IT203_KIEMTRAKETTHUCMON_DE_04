import java.util.Scanner;
import java.util.Stack;

public class Ex03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // nhap vao mot so
        System.out.println("nhập vào một số nguyên không âm: ");
        int n = sc.nextInt();

        if(n < 0) {
            System.out.println("Lỗi: số không hợp lệ");
            sc.close();
            return;
        }

//        StringBuilder binary = new StringBuilder();
//        if (n == 0) {
//            binary = new StringBuilder("0");
//        } else {
//            while (n > 0) {
//                int remainder = n % 2;
//                binary.insert(0, remainder);
//                n /= 2;
//            }
//        }
//

        // stack<Integer> để lưu trữ các phần tử nhị phân
        Stack<Integer> st = new Stack<>();
        if(n == 0) {
            st.push(0);
        } else {
            while (n > 0) {
                int ketQua = n % 2;
                st.push(ketQua);
                n /= 2;
            }

        }
        while(!st.isEmpty()) {
            System.out.print(st.pop());
        }




        sc.close();
    }
}
