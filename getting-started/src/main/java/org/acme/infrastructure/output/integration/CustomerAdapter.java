package org.acme.infrastructure.output.integration;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.acme.application.port.CustomerOutPort;
import org.acme.domain.Customer;
import org.acme.infrastructure.output.persistence.CustomerEntity;

@Slf4j
@RequiredArgsConstructor
@ApplicationScoped
public class CustomerAdapter implements CustomerOutPort {

  @Override
  public List<Customer> getAllCustomer() {
    // Se combina la obtención, el streaming y el mapeo en un solo pipeline fluido.
    log.info("adapter", CustomerEntity.listAll());
    return CustomerEntity.<CustomerEntity>listAll()
        .stream()
        .map(entity -> new Customer(
            entity.getId(),
            entity.getName(),
            entity.getAddress(),
            entity.getEmail(),
            entity.getPhoneNumber()
        ))
        .collect(Collectors.toList());
  }
}
