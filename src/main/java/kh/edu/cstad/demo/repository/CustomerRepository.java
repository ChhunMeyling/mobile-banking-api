package kh.edu.cstad.demo.repository;

import kh.edu.cstad.demo.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    // SELECT * FROM customer WHERE phone_number =?1;
    Optional<Customer> findByPhoneNumber(String phoneNumber);
    //Check id user have an information ?
    boolean existsByEmail(String email); // ដាក់ parameter email ដើម្បីអោយ user បោះ  email ទៅដើម្បីgenerate sql check existByEmail
    boolean existsByPhoneNumber(String phoneNumber);



    List<Customer> findAllByIsDeletedFalse();
    // JPQL
    @Modifying
    @Query(value = """
       UPDATE Customer c SET c.isDeleted = TRUE
              WHERE c.phoneNumber = :phoneNumber
       """)
    void disableByPhoneNumber(String phoneNumber);

    @Query(value = """
        SELECT EXISTS (SELECT c.id
                FROM Customer c
                        WHERE c.phoneNumber = ?1)
        """)
    boolean isExistsByPhoneNumber(String phoneNumber);
}
