package com.Stock.Stockini.service.customer;

import com.Stock.Stockini.dto.CustomerRequestDto;
import com.Stock.Stockini.dto.CustomerRestDTO;
import com.Stock.Stockini.dto.LocationRestDTO;
import com.Stock.Stockini.entity.Customer;
import com.Stock.Stockini.entity.Location;
import com.Stock.Stockini.exception.ResourceNotFoundException;
import com.Stock.Stockini.repository.CustomerRepository;
import com.Stock.Stockini.repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService{
    private final CustomerRepository customerRepository;
    private final LocationRepository locationRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository, LocationRepository locationRepository) {
        this.customerRepository = customerRepository;
        this.locationRepository = locationRepository;
    }



    @Override
    public void addCustomer(CustomerRequestDto customerRequestDto) {
//        if (customerRepository.findAll().stream()
//                .anyMatch(c -> c.getEmail().equals(customer.getEmail()))) {
//            throw new SourceExistException("Un client avec cet email existe déjà");
//        }

        Customer customer = new Customer(customerRequestDto.getFirstName(),
                customerRequestDto.getLastName(),
                customerRequestDto.getPhone(),
                customerRequestDto.getEmail());

        customer.setCreatedAt(LocalDate.now());
        customer.setStatus(true);

        Location location = new Location(customerRequestDto.getLocation().getTown(), customerRequestDto.getLocation().getPostalCode());
        location.setCreatedAt(LocalDate.now());
        location.setStatus(true);
        Location locationSaved = this.locationRepository.save(location);
        customer.setLocation(locationSaved);
        this.locationRepository.save(location);
        this.customerRepository.save(customer);
    }

    @Override
    public CustomerRequestDto getCustomerById(String idCustomer) {
        Customer customer = customerRepository.findById(idCustomer).orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        LocationRestDTO locationRestDTO = new LocationRestDTO(customer.getLocation().getLocationId(),
                customer.getLocation().getTown(), customer.getLocation().getStreet());
        return new CustomerRequestDto(customer.getIdCustomer(),
                customer.getLastName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhone());
    }

    @Override
    public List<CustomerRestDTO> getAllCustomer() {
        return this.customerRepository.findAll()
                .stream().map(customer -> {
                    if (customer.getLocation() == null)
                        return new CustomerRestDTO(customer.getIdCustomer(), customer.getFirstName(),
                                customer.getLastName(), customer.getEmail(), customer.getPhone());
                    else {
                        LocationRestDTO locationRestDTO = new LocationRestDTO(customer.getLocation().getLocationId(),
                                customer.getLocation().getTown(), customer.getLocation().getStreet());

                        return new CustomerRestDTO(customer.getIdCustomer(), customer.getFirstName(), customer.getLastName(),
                                customer.getEmail(), customer.getPhone(), locationRestDTO.getTown(),locationRestDTO.getPostalCode());
                    }

                }).toList();
    }

    @Override
    public void updateCustomer(String idCustomer, Customer customer) {

        //Rechercher l'ancien customer
        Customer oldCustomer = this.customerRepository.findById(idCustomer).get();

        //Modifier les valeurs de l'ancien customer
        oldCustomer.setFirstName(customer.getFirstName());
        oldCustomer.setLastName(customer.getLastName());
        oldCustomer.setEmail(customer.getEmail());
        oldCustomer.setPhone(customer.getPhone());
        oldCustomer.setUpdatedAt(LocalDate.now());

        //sauvegarde
        this.customerRepository.saveAndFlush(oldCustomer);
    }

    @Override
    public void deleteCustomer(String idCustomer) {
        this.customerRepository.deleteById(idCustomer);
    }
}
