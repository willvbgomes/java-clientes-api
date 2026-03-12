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
}