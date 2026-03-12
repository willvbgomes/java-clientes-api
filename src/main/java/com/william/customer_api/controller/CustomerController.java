package com.william.customer_api.controller;

import com.william.customer_api.dto.CustomerRequest;
import com.william.customer_api.model.Customer;
import com.william.customer_api.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
@Tag(name = "Clientes", description = "Gerenciamento de clientes e endereços")
public class CustomerController {
  private final CustomerService customerService;

  @PostMapping
  @Operation(summary = "Criar um novo cliente", description = "Cadastra um cliente e busca o endereço automaticamente via ViaCEP")
  public ResponseEntity<Customer> createCustomer(@RequestBody @Valid CustomerRequest request) {
    var customer = customerService.createCustomer(request.nome(), request.cep());

    return ResponseEntity.status(HttpStatus.CREATED).body(customer);
  }

  @GetMapping
  @Operation(summary = "Listar todos os clientes", description = "Retorna a lista de todos os clientes cadastrados com seus respectivos endereços")
  public ResponseEntity<List<Customer>> getCustomers() {
    var customers = customerService.findAll();

    return ResponseEntity.ok(customers);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar cliente por ID")
  public ResponseEntity<Customer> getCustomerById(@PathVariable UUID id) {
    return ResponseEntity.ok(customerService.findById(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar um cliente")
  public ResponseEntity<Customer> updateCustomer(
      @PathVariable UUID id,
      @RequestBody @Valid CustomerRequest request) {
    var updated = customerService.updateCustomer(id, request.nome(), request.cep());

    return ResponseEntity.ok(updated);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Excluir um cliente")
  public void deleteCustomer(@PathVariable UUID id) {
    customerService.deleteCustomer(id);
  }
}