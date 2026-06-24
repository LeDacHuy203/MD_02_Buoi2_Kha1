import java.util.Scanner;

public class Kha1 {
   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       // Nhập dữ liệu đầu vào
       int n = Integer.parseInt(scanner.nextLine());

       // Kiểm tra tính hợp lệ của N
       if (n <= 0) {
           // Thêm dấu chấm ở cuối để khớp chính xác với kết quả mong đợi
           System.out.println("Số nhập vào không hợp lệ.");
       } else {
           // Nếu hợp lệ, tiến hành tính tổng từ 1 đến N
           int sum = 0;
           for (int i = 1; i <= n; i++) {
               sum += i;
           }
           // In kết quả theo đúng định dạng test case 1, 2, 3
           System.out.printf("Tổng các số từ 1 đến %d là: %d\n", n, sum);
       }

       scanner.close();
    }
}
