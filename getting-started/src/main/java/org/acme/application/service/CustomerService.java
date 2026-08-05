package org.acme.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.acme.application.port.CustomerInputPort;
import org.acme.domain.Customer;
import org.acme.infrastructure.output.integration.CustomerAdapter;


@RequiredArgsConstructor
@ApplicationScoped
public class CustomerService implements CustomerInputPort {

private  final CustomerAdapter customerAdapter;

  @Override
  public List<Customer> getAllCustomer() {
    return customerAdapter.getAllCustomer();
  }
}
