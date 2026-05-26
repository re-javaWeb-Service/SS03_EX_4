package com.re.bt4;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(
        path = "/sinhvien",
        produces = {"application/json", "application/xml"}
    )
    public List<SinhVien> getSinhVienList() {
        List<SinhVien> danhSach = new ArrayList<>();
        
        // Thêm dữ liệu mẫu
        danhSach.add(new SinhVien("SV001", "Nguyễn Văn A", 8.5));
        danhSach.add(new SinhVien("SV002", "Trần Thị B", 9.0));
        danhSach.add(new SinhVien("SV003", "Lê Văn C", 7.8));
        danhSach.add(new SinhVien("SV004", "Phạm Thị D", 8.2));
        danhSach.add(new SinhVien("SV005", "Hoàng Văn E", 7.5));
        
        return danhSach;
    }
}
