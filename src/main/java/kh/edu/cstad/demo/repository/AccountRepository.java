package kh.edu.cstad.demo.repository;

import kh.edu.cstad.demo.domain.Account;
import kh.edu.cstad.demo.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

//JpaRepository<entity,datatype of primary key>
public interface AccountRepository extends JpaRepository<Account, Integer> {
    Optional<Account> findByActNo(String actNo);
    List<Account> findByCustomerPhoneNumber(String phoneNumber);
    //Optional<Account> findByPhoneNumber(String phoneNumber);
}
