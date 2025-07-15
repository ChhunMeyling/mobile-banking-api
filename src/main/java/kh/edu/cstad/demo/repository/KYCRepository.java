package kh.edu.cstad.demo.repository;

import kh.edu.cstad.demo.domain.KYC;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface KYCRepository extends JpaRepository<KYC, Integer> {


}

