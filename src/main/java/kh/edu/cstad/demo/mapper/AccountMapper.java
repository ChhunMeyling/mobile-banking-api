package kh.edu.cstad.demo.mapper;

import kh.edu.cstad.demo.domain.Account;
import kh.edu.cstad.demo.domain.Customer;
import kh.edu.cstad.demo.dto.AccountResponse;
import kh.edu.cstad.demo.dto.CreateAccountRequest;
import kh.edu.cstad.demo.dto.UpdateAccountRequest;
import kh.edu.cstad.demo.dto.UpdateCustomerRequest;
import org.mapstruct.*;

@Mapper(componentModel="spring")
public interface AccountMapper {


    Account toAccount(CreateAccountRequest createAccountRequest);

    @Mapping(source = "customer.fullName", target = "fullName")
    @Mapping(source = "accountType.typeName", target = "typeName")

    AccountResponse fromAccount(Account account);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toAccountPartially(UpdateAccountRequest updateAccountRequest, @MappingTarget Account account);
}
