public class Nguoi {
    private String hoTen_339;
    private String ngaySinh_339;   // dd/MM/yyyy
    private String queQuan_339;

    public Nguoi() {}

    public Nguoi(String hoTen_339, String ngaySinh_339, String queQuan_339) {
        this.hoTen_339 = hoTen_339;
        this.ngaySinh_339 = ngaySinh_339;
        this.queQuan_339 = queQuan_339;
    }

    public String getHoTen() { return hoTen_339; }
    public void setHoTen(String hoTen_339) { this.hoTen_339 = hoTen_339; }

    public String getNgaySinh() { return ngaySinh_339; }
    public void setNgaySinh(String ngaySinh_339) { this.ngaySinh_339 = ngaySinh_339; }

    public String getQueQuan() { return queQuan_339; }
    public void setQueQuan(String queQuan_339) { this.queQuan_339 = queQuan_339; }

    public void hienThi() {
        System.out.println("Ho ten: " + hoTen_339 +
                           " | Ngay sinh: " + ngaySinh_339 +
                           " | Que quan: " + queQuan_339);
    }

    public String getNamSinh() {
        // Lấy 4 ký tự cuối của chuỗi yyyy từ định dạng dd/MM/yyyy
        if (ngaySinh_339.length() >= 4) {
            return ngaySinh_339.substring(ngaySinh_339.length() - 4);
        }
        return "";
    }
}
