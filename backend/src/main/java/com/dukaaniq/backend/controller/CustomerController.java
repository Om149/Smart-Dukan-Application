package com.dukaaniq.backend.controller;
import com.dukaaniq.backend.entity.Customer; import com.dukaaniq.backend.repository.CustomerRepository;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException; import java.util.List;
@RestController @RequestMapping("/api/customers") public class CustomerController {
 private final CustomerRepository repo; public CustomerController(CustomerRepository r){repo=r;}
 @GetMapping public List<Customer> all(@RequestParam(required=false) String search){return search==null||search.isBlank()?repo.findAll():repo.findByNameContainingIgnoreCaseOrPhoneContaining(search,search);}
 @GetMapping("/{id}") public Customer one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Customer not found"));}
 @PostMapping public Customer create(@RequestBody Customer c){c.id=null;if(c.name==null||c.name.isBlank())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Name is required");return repo.save(c);}
 @PutMapping("/{id}") public Customer update(@PathVariable Long id,@RequestBody Customer c){one(id);c.id=id;return repo.save(c);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.delete(one(id));}
}
