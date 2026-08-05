package org.acme.application.port;

import java.util.List;
import org.acme.domain.Customer;

public interface CustomerOutPort {

   List<Customer>  getAllCustomer();

}
