package org.example.cau3.controller;

import jakarta.validation.Valid;
import org.example.cau3.entity.GiaoDich;
import org.example.cau3.service.GiaoDichService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/giaodich")
public class GiaoDichController {

    private final GiaoDichService giaoDichService;

    // Áp dụng Dependency Injection (Câu 4)
    @Autowired
    public GiaoDichController(GiaoDichService giaoDichService) {
        this.giaoDichService = giaoDichService;
    }

    // GET: Lấy tất cả giao dịch
    @GetMapping
    public List<GiaoDich> getAllGiaoDich() {
        return giaoDichService.getAllGiaoDich();
    }

    // POST: Tạo giao dịch mới
    @PostMapping
    public ResponseEntity<GiaoDich> createGiaoDich(@Valid @RequestBody GiaoDich giaoDich) {
        GiaoDich savedGiaoDich = giaoDichService.createGiaoDich(giaoDich);
        return ResponseEntity.ok(savedGiaoDich);
    }

    // GET: Lấy thông tin theo mã
    @GetMapping("/{ma_giao_dich}")
    public ResponseEntity<GiaoDich> getGiaoDich(@PathVariable("ma_giao_dich") String id) {
        return giaoDichService.getGiaoDichById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()); // Trả về 404 nếu không tìm thấy
    }

    // PUT: Cập nhật giao dịch
    @PutMapping("/{ma_giao_dich}")
    public ResponseEntity<GiaoDich> updateGiaoDich(@PathVariable("ma_giao_dich") String id, @Valid @RequestBody GiaoDich giaoDichDetails) {
        return giaoDichService.updateGiaoDich(id, giaoDichDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()); // Trả về 404 nếu không tìm thấy
    }

    // DELETE: Xóa giao dịch
    @DeleteMapping("/{ma_giao_dich}")
    public ResponseEntity<Void> deleteGiaoDich(@PathVariable("ma_giao_dich") String id) {
        if (giaoDichService.deleteGiaoDich(id)) {
            return ResponseEntity.ok().build(); // Trả về 200 OK
        } else {
            return ResponseEntity.notFound().build(); // Trả về 404 nếu không tìm thấy
        }
    }
}