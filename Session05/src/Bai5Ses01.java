import java.util.*;

public class Bai5Ses01 {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            showMenu();
            System.out.print("Chọn chức năng: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1:
                    twoSum();
                    break;
                case 2:
                    moveZeroes();
                    break;
                case 3:
                    validPalindrome();
                    break;
                case 4:
                    reverseWords();
                    break;
                case 5:
                    happyNumber();
                    break;
                case 0:
                    System.out.println("Thoát chương trình");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

            System.out.println("Nhấn Enter để quay lại menu...");
            sc.nextLine();
        }
    }

    // ================= MENU =================
    public static void showMenu() {
        System.out.println("========== MENU ==========");
        System.out.println("1. Two Sum");
        System.out.println("2. Move Zeroes");
        System.out.println("3. Valid Palindrome");
        System.out.println("4. Reverse Words");
        System.out.println("5. Happy Number");
        System.out.println("0. Thoát");
        System.out.println("==========================");
    }

    // ================= FR1 =================
    public static void twoSum() {
        System.out.println("1. Nhập dữ liệu thủ công");
        System.out.println("2. Sử dụng dữ liệu mẫu");
        System.out.print("Chọn: ");
        int opt = Integer.parseInt(sc.nextLine());

        int[] arr;
        int target;

        if (opt == 2) {
            arr = new int[]{2, 7, 11, 15};
            target = 9;
            System.out.println("Mảng mẫu: 2 7 11 15");
            System.out.println("Target = 9");
        } else {
            System.out.print("Nhập số phần tử: ");
            int n = Integer.parseInt(sc.nextLine());
            arr = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("arr[" + i + "] = ");
                arr[i] = Integer.parseInt(sc.nextLine());
            }
            System.out.print("Nhập target: ");
            target = Integer.parseInt(sc.nextLine());
        }

        boolean found = false;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Tìm thấy tại vị trí: i=" + i + ", j=" + j);
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        if (!found) {
            System.out.println("Không tìm thấy cặp số phù hợp");
        }
    }

    // ================= FR2 =================
    public static void moveZeroes() {
        System.out.println("1. Nhập dữ liệu thủ công");
        System.out.println("2. Sử dụng dữ liệu mẫu");
        System.out.print("Chọn: ");
        int opt = Integer.parseInt(sc.nextLine());

        int[] arr;

        if (opt == 2) {
            arr = new int[]{0, 1, 0, 3, 12};
            System.out.println("Mảng mẫu: 0 1 0 3 12");
        } else {
            System.out.print("Nhập số phần tử: ");
            int n = Integer.parseInt(sc.nextLine());
            arr = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("arr[" + i + "] = ");
                arr[i] = Integer.parseInt(sc.nextLine());
            }
        }

        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index++] = arr[i];
            }
        }
        while (index < arr.length) {
            arr[index++] = 0;
        }

        System.out.print("Kết quả: ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    // ================= FR3 =================
    public static void validPalindrome() {
        System.out.println("1. Nhập chuỗi thủ công");
        System.out.println("2. Sử dụng chuỗi mẫu");
        System.out.print("Chọn: ");
        int opt = Integer.parseInt(sc.nextLine());

        String input;
        if (opt == 2) {
            input = "A man, a plan, a canal: Panama";
            System.out.println("Chuỗi mẫu: " + input);
        } else {
            System.out.print("Nhập chuỗi: ");
            input = sc.nextLine();
        }

        String cleaned = input.replaceAll("[^a-zA-Z]", "").toLowerCase();
        int left = 0;
        int right = cleaned.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("Kết quả: " + isPalindrome);
    }

    // ================= FR4 =================
    public static void reverseWords() {
        System.out.println("1. Nhập chuỗi thủ công");
        System.out.println("2. Sử dụng chuỗi mẫu");
        System.out.print("Chọn: ");
        int opt = Integer.parseInt(sc.nextLine());

        String input;
        if (opt == 2) {
            input = "  world   hello  ";
            System.out.println("Chuỗi mẫu: " + input);
        } else {
            System.out.print("Nhập chuỗi: ");
            input = sc.nextLine();
        }

        String[] words = input.trim().split("\\s+");
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i]);
            if (i != 0) System.out.print(" ");
        }
        System.out.println();
    }

    // ================= FR5 =================
    public static void happyNumber() {
        System.out.println("1. Nhập số thủ công");
        System.out.println("2. Sử dụng số mẫu");
        System.out.print("Chọn: ");
        int opt = Integer.parseInt(sc.nextLine());

        int n;
        if (opt == 2) {
            n = 19;
            System.out.println("Số mẫu: 19");
        } else {
            System.out.print("Nhập số n: ");
            n = Integer.parseInt(sc.nextLine());
        }

        int[] history = new int[100];
        int count = 0;

        while (n != 1) {
            int temp = n;
            int sum = 0;
            while (temp > 0) {
                int digit = temp % 10;
                sum += digit * digit;
                temp /= 10;
            }

            for (int i = 0; i < count; i++) {
                if (history[i] == sum) {
                    System.out.println("Không phải số hạnh phúc");
                    return;
                }
            }
            history[count++] = sum;
            n = sum;
        }
        System.out.println("Là số hạnh phúc");
    }
}