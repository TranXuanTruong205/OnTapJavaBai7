import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc_339 = new Scanner(System.in);
        ArrayList<HSHocSinh> ds_339 = new ArrayList<>();

        System.out.print("Nhap so hoc sinh: ");
        int n = Integer.parseInt(sc_339.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("=== Hoc sinh " + (i + 1) + " ===");
            System.out.print("Ho ten: ");
            String hoTen = sc_339.nextLine();
            System.out.print("Ngay sinh (dd/MM/yyyy): ");
            String ngaySinh = sc_339.nextLine();
            System.out.print("Que quan: ");
            String queQuan = sc_339.nextLine();
            System.out.print("Lop: ");
            String lop = sc_339.nextLine();
            System.out.print("Khoa hoc: ");
            String khoaHoc = sc_339.nextLine();
            System.out.print("Ky hoc: ");
            String kyHoc = sc_339.nextLine();

            ds_339.add(new HSHocSinh(hoTen, ngaySinh, queQuan, lop, khoaHoc, kyHoc));
        }

        // Học sinh sinh năm 1985 và quê ở Thái Nguyên
        System.out.println("\n=== Hoc sinh sinh nam 1985 va que Thai Nguyen ===");
        for (HSHocSinh hs : ds_339) {
            if (hs.getNamSinh().equals("1985") &&
                hs.getQueQuan().equalsIgnoreCase("Thai Nguyen")) {
                hs.hienThi();
            }
        }

        // Học sinh của lớp 10A1
        System.out.println("\n=== Hoc sinh lop 10A1 ===");
        for (HSHocSinh hs : ds_339) {
            if (hs.getLop().equalsIgnoreCase("10A1")) {
                hs.hienThi();
            }
        }

        sc_339.close();
    }
}
