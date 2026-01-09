package com.example.demo.bootstrap;

import com.example.demo.dao.CustomerRepository;
import com.example.demo.entities.Customer;
import com.example.demo.entities.Division;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(BootstrapData.class);
    private final CustomerRepository customerRepository;

    public BootstrapData(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        try {
            // Create a single Division
            Division arizonaDivision = new Division(2, 1);
            arizonaDivision.setDivision_name("Arizona");

            // Log division creation
            log.info("Division created: {}", arizonaDivision);

            // Create Customers with the same Division and a phone number
            Customer customer1 = new Customer("1234 1st street", "John", "Smith", "84116", "555-1234", arizonaDivision);
            log.info("Customer 1 created: {}", customer1);

            Customer customer2 = new Customer("5678 2nd street", "Jane", "Doe", "84117", "555-5678", arizonaDivision);
            log.info("Customer 2 created: {}", customer2);

            Customer customer3 = new Customer("9101 3rd street", "Mike", "Johnson", "84118", "555-9101", arizonaDivision);
            log.info("Customer 3 created: {}", customer3);

            Customer customer4 = new Customer("1121 4th street", "Emily", "Davis", "84119", "555-1121", arizonaDivision);
            log.info("Customer 4 created: {}", customer4);

            Customer customer5 = new Customer("3141 5th street", "David", "Wilson", "84120", "555-3141", arizonaDivision);
            log.info("Customer 5 created: {}", customer5);

            // Save Customers
            customerRepository.save(customer1);
            log.info("Customer 1 saved");

            customerRepository.save(customer2);
            log.info("Customer 2 saved");

            customerRepository.save(customer3);
            log.info("Customer 3 saved");

            customerRepository.save(customer4);
            log.info("Customer 4 saved");

            customerRepository.save(customer5);
            log.info("Customer 5 saved");

            log.info("Customers and Divisions have been initialized successfully.");
        } catch (Exception e) {
            log.error("An error occurred while initializing the data: ", e);
            throw e;
        }
    }
}
