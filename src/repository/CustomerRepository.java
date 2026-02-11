package repository;

import domain.Customer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerRepository {
    private final Map<String, Customer> CustomerById = new HashMap<>();

    public List<Customer> findAll() {
        return new ArrayList<>(CustomerById.values());
    }

    public void save(Customer c) {
        CustomerById.put(c.getId(), c);
    }
}
