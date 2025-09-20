public class HSHocSinh extends Nguoi {
    private String lop_339;
    private String khoaHoc_339;
    private String kyHoc_339;

    public HSHocSinh() {}

    public HSHocSinh(String hoTen_339, String ngaySinh_339, String queQuan_339,
                     String lop_339, String khoaHoc_339, String kyHoc_339) {
        super(hoTen_339, ngaySinh_339, queQuan_339);
        this.lop_339 = lop_339;
        this.khoaHoc_339 = khoaHoc_339;
        this.kyHoc_339 = kyHoc_339;
    }

    public String getLop() { return lop_339; }
    public void setLop(String lop_339) { this.lop_339 = lop_339; }

    public String getKhoaHoc() { return khoaHoc_339; }
    public void setKhoaHoc(String khoaHoc_339) { this.khoaHoc_339 = khoaHoc_339; }

    public String getKyHoc() { return kyHoc_339; }
    public void setKyHoc(String kyHoc_339) { this.kyHoc_339 = kyHoc_339; }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("   Lop: " + lop_339 +
                           " | Khoa hoc: " + khoaHoc_339 +
                           " | Ky hoc: " + kyHoc_339);
    }
}
