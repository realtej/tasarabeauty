package com.tasara.tasarabeauty.repository;

import com.tasara.tasarabeauty.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminRepository extends JpaRepository<Admin, String>{
    public List<Admin> findAll();
}
