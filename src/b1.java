import java.util.*;
public class b1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập số lượng học sinh
        System.out.print("Nhập số lượng học sinh: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Số lượng không hợp lệ");
            return;
        }

        List<Integer> list = new ArrayList<>();

        // Nhập danh sách mã học sinh
        System.out.println("Nhập danh sách mã học sinh: ");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        // Dùng HashSet để loại trùng
        Set<Integer> set = new HashSet<>(list);

        // Chuyển lại sang List để sắp xếp
        List<Integer> result = new ArrayList<>(set);
        Collections.sort(result);

        // Kết quả
        System.out.println("Số học sinh nhận học bổng: " + result.size());
        System.out.print("Danh sách đã sắp xếp: ");
        for (int id : result) {
            System.out.print(id + " ");

        }
    }
}