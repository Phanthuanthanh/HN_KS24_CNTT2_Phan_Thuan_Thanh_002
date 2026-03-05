import java.util.*;
public class b2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Nhập chuỗi
        System.out.print("Nhập chuỗi: ");
        String input = sc.nextLine();

        if (input.trim().isEmpty()) {
            System.out.println("Chuỗi không được để trống");
            return;
        }

        // Bỏ dấu chấm và dấu phẩy
        input = input.replace(".", "")
                .replace(",", "");
        String[] words = input.split("\\s+");

        // Sử dụng Map để lưu
        Map<Integer, List<String>> map = new HashMap<>();

        for (String word : words) {
            if (word.isEmpty()) continue;
            int length = word.length();
            if (!map.containsKey(length)) {
                map.put(length, new ArrayList<>());
            }
            if (!map.get(length).contains(word)) {
                map.get(length).add(word);
            }
        }

        //Sắp xếp key tăng dần
        List<Integer> keys = new ArrayList<>(map.keySet());
        for (int i = 0; i < keys.size() - 1; i++) {
            for (int j = i + 1; j < keys.size(); j++) {
                if (keys.get(i) > keys.get(j)) {
                    int temp = keys.get(i);
                    keys.set(i, keys.get(j));
                    keys.set(j, temp );
                }
            }
        }

        // Kết quả
        System.out.println("Phân loại theo độ dài:");
        for (int key : keys) {
            System.out.println( key + " ký tự: " + map.get(key));
        }
    }
}
