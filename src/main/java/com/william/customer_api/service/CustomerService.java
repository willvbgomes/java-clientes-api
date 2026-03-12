package com.william.customer_api.service;

import com.william.customer_api.dto.ViaCepResponse;
import com.william.customer_api.model.Address;
import com.william.customer_api.model.Customer;
import com.william.customer_api.repository.AddressRepository;
import com.william.customer_api.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerService {
  private final CustomerRepository customerRepository;
  private final AddressRepository addressRepository;
  private final RestClient restClient;

  @Transactional
  public Customer createCustomer(String name, String zipCode) {
    var address = getOrCreateAddress(zipCode);
    var customer = new Customer();
    customer.setNome(name);
    customer.setEndereco(address);

    return customerRepository.save(customer);
  }

  public List<Customer> findAll() {
    return customerRepository.findAll();
  }

  public Customer findById(UUID id) {
    return customerRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
  }

  @Transactional
  public Customer updateCustomer(UUID id, String newName, String newZipCode) {
    var customer = findById(id);

    customer.setNome(newName);

    if (!customer.getEndereco().getCep().equals(newZipCode)) {
      var address = getOrCreateAddress(newZipCode);
      customer.setEndereco(address);
    }

    return customerRepository.save(customer);
  }

  @Transactional
  public void deleteCustomer(UUID id) {
    var customer = findById(id);

    customerRepository.delete(customer);
  }

  private Address getOrCreateAddress(String zipCode) {
    return addressRepository.findById(zipCode)
        .orElseGet(() -> {
          var viaCepData = fetchExternalAddress(zipCode);
          var newAddress = mapToEntity(viaCepData);

          return addressRepository.save(newAddress);
        });
  }

  private ViaCepResponse fetchExternalAddress(String zipCode) {
    return restClient.get()
        .uri("{cep}/json/", zipCode)
        .retrieve()
        .body(ViaCepResponse.class);
  }

  private Address mapToEntity(ViaCepResponse dto) {
    return new Address(
        dto.cep(),
        dto.logradouro(),
        dto.bairro(),
        dto.localidade(),
        dto.uf(),
        dto.estado());
  }
}