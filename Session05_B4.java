package Test;
import java.util.*;

public class Session05_B4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- CÔNG CỤ KIỂM TRA CHUỖI ĐỐI XỨNG PALINDROME ---");
        System.out.print("Nhập chuỗi văn bản: ");
        String inputText = scanner.nextLine();
        // Loại bỏ ký tự đặc biệt, khoảng trắng và chuyển về chữ thường
        String cleanedText = inputText.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        // Sử dụng StringBuilder để đảo ngược chuỗi
        StringBuilder sb = new StringBuilder(cleanedText);
        String reversedText = sb.reverse().toString();
        // Kiểm tra chuỗi đối xứng
        boolean isPalindrome = cleanedText.equals(reversedText);
        // Hiển thị kết quả
        System.out.println();
        System.out.println("+-------------------------------------------------------+");
        System.out.println("|        KẾT QUẢ PHÂN TÍCH CHUỖI ĐỐI XỨNG              |");
        System.out.println("+-------------------------------------------------------+");
        System.out.printf("| Chuỗi gốc:      %-38s |%n", inputText);
        System.out.printf("| Chuỗi làm sạch: %-38s |%n", cleanedText);
        System.out.printf("| Chuỗi đảo ngược:%-38s |%n", reversedText);
        System.out.println("|-------------------------------------------------------|");
        if (isPalindrome) {
            System.out.println("| KẾT LUẬN: LÀ CHUỖI ĐỐI XỨNG PALINDROME HOÀN HẢO      |");
        }
        else {
            System.out.println("| KẾT LUẬN: KHÔNG PHẢI CHUỖI ĐỐI XỨNG PALINDROME       |");
        }
        System.out.println("+-------------------------------------------------------+");
    }
}
