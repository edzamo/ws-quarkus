package org.acme.infrastructure.input.web;


import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.acme.application.port.CustomerInputPort;
import org.acme.domain.Customer;
import org.acme.infrastructure.input.dto.CustomerDto;

@Path("/api/customers")
@Slf4j
@RequiredArgsConstructor
public class CustomerResource {

private final CustomerInputPort customerInputPort;

  @GET
  @Path("/getCustomer")
  @Produces(APPLICATION_JSON)
  public List<CustomerDto> getAllCustomer(){
    log.info("controller", customerInputPort.getAllCustomer());
  return customerInputPort.getAllCustomer()
      .stream()
      .map(customer -> new CustomerDto(
          customer.name(),
          customer.address(),
          customer.email(),
          customer.phoneNumber()
      ))
      .toList();
}



}