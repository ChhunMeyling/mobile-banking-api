package kh.edu.cstad.demo.repository;

import kh.edu.cstad.demo.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    // SELECT * FROM customer WHERE phone_number =?1;
    Optional<Customer> findByPhoneNumber(String phoneNumber);
    //Check id user have an information ?
    boolean existsByEmail(String email); // ដាក់ parameter email ដើម្បីអោយ user បោះ  email ទៅដើម្បីgenerate sql check existByEmail
    boolean existsByPhoneNumber(String phoneNumber);

}
