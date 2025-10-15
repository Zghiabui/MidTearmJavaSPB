package org.example.cau3.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Table(name = "GiaoDich")
@Data // Annotation của Lombok để tự tạo getter, setter, toString,...
public class GiaoDich {

    @Id
    @Column(name = "ma_giao_dich")
    // Yêu cầu lỗi 400: mã phải có đúng 6 ký tự
    @Size(min = 6, max = 6, message = "Mã giao dịch phải có đúng 6 ký tự")
    private String maGiaoDich;

    @Column(name = "mo_ta", nullable = false)
    // Yêu cầu lỗi 400: mô tả không được rỗng
    @NotBlank(message = "Mô tả không được để trống")
    private String moTa;

    @Column(name = "so_tien", nullable = false)
    @PositiveOrZero(message = "Số tiền không được âm")
    private Double soTien;

    @Column(name = "loai_giao_dich", nullable = false)
    @NotBlank(message = "Loại giao dịch không được để trống")
    private String loaiGiaoDich;
}