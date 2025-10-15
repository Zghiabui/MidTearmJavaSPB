package org.example.cau3.service;

import org.example.cau3.entity.GiaoDich;
import org.example.cau3.repository.GiaoDichRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GiaoDichService {

    private final GiaoDichRepository giaoDichRepository;

    // Áp dụng Dependency Injection (Câu 4) qua constructor
    @Autowired
    public GiaoDichService(GiaoDichRepository giaoDichRepository) {
        this.giaoDichRepository = giaoDichRepository;
    }

    public List<GiaoDich> getAllGiaoDich() {
        return giaoDichRepository.findAll();
    }

    public GiaoDich createGiaoDich(GiaoDich giaoDich) {
        return giaoDichRepository.save(giaoDich);
    }

    public Optional<GiaoDich> getGiaoDichById(String id) {
        return giaoDichRepository.findById(id);
    }

    public Optional<GiaoDich> updateGiaoDich(String id, GiaoDich giaoDichDetails) {
        return giaoDichRepository.findById(id).map(giaoDich -> {
            giaoDich.setMoTa(giaoDichDetails.getMoTa());
            giaoDich.setSoTien(giaoDichDetails.getSoTien());
            giaoDich.setLoaiGiaoDich(giaoDichDetails.getLoaiGiaoDich());
            return giaoDichRepository.save(giaoDich);
        });
    }

    public boolean deleteGiaoDich(String id) {
        if (giaoDichRepository.existsById(id)) {
            giaoDichRepository.deleteById(id);
            return true;
        }
        return false;
    }
}