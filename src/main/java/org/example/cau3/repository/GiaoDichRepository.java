package org.example.cau3.repository;

import org.example.cau3.entity.GiaoDich;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GiaoDichRepository extends JpaRepository<GiaoDich, String> {
    // JpaRepository đã cung cấp sẵn các phương thức CRUD cơ bản
    // như save(), findById(), findAll(), deleteById(),...
}