package kh.edu.cstad.demo.mapper;

import kh.edu.cstad.demo.domain.Customer;
import kh.edu.cstad.demo.dto.CreateCustomerRequest;
import kh.edu.cstad.demo.dto.CustomerResponse;
import kh.edu.cstad.demo.dto.UpdateCustomerRequest;
import org.mapstruct.*;

//(componentModel="spring") ដាក់ដើម្បីអោយ implementation បង្កើត bean
@Mapper(componentModel="spring")
public interface CustomerMapper {

    // Map from
    //DTO -> Model
    //Model -> DTO
    //return type is converted data
    //parameter is source data

    //Map Customer to CustomerResponse
//    @Mapping(source = "kyc.nationalCardId", target = "nationalCardId")
//    @Mapping(source = "kyc.isVerified", target = "isVerified")
    @Mapping(target = "verify", expression = "java(customer.getKyc() != null ? customer.getKyc().getIsVerified() : false)")
    CustomerResponse fromCustomer(Customer customer);
    Customer toCustomer(CreateCustomerRequest createCustomerRequest);
    //Partially update
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toCustomerPartially(UpdateCustomerRequest updateCustomerRequest ,@MappingTarget Customer customer);
}
