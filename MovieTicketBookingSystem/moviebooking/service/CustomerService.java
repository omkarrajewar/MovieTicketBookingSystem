package moviebooking.service;

import moviebooking.exception.CustomerNotFoundException;
import moviebooking.model.Customer;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Handles all business logic related to customers.
 */
public class CustomerService {

    private Map<Integer, Customer> customers;

    public CustomerService() {
        this.customers = new HashMap<>();
    }

    /**
     * Registers a new customer.
     * Prevents duplicate customer IDs.
     *
     * @return true if registration succeeded, false if the ID already exists.
     */
    public boolean registerCustomer(Customer customer) {
        if (customers.containsKey(customer.getCustomerId())) {
            return false;
        }
        customers.put(customer.getCustomerId(), customer);
        return true;
    }

    /**
     * Checks whether a customer with the given ID already exists.
     */
    public boolean isCustomerIdExists(int customerId) {
        return customers.containsKey(customerId);
    }

    /**
     * Retrieves a customer by ID.
     * Throws CustomerNotFoundException if the customer does not exist.
     */
    public Customer getCustomerById(int customerId) throws CustomerNotFoundException {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer with ID " + customerId + " not found!");
        }
        return customer;
    }

    /**
     * Returns all registered customers.
     */
    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }

    /**
     * Returns true if there is at least one registered customer.
     */
    public boolean hasCustomers() {
        return !customers.isEmpty();
    }
}
