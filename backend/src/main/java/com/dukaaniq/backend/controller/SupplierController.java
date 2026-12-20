package com.dukaaniq.backend.controller;
import com.dukaaniq.backend.entity.Supplier; import com.dukaaniq.backend.repository.SupplierRepository;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException; import java.util.List;
@RestController @RequestMapping("/api/suppliers") public class SupplierController {
 private final SupplierRepository repo; public SupplierController(SupplierRepository r){repo=r;}
 @GetMapping public List<Supplier> all(@RequestParam(required=false) String search){return search==null||search.isBlank()?repo.findAll():repo.findByNameContainingIgnoreCaseOrPhoneContaining(search,search);}
 @GetMapping("/{id}") public Supplier one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Supplier not found"));}
 @PostMapping public Supplier create(@RequestBody Supplier s){s.id=null;if(s.name==null||s.name.isBlank())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Name is required");return repo.save(s);}
 @PutMapping("/{id}") public Supplier update(@PathVariable Long id,@RequestBody Supplier s){one(id);s.id=id;return repo.save(s);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.delete(one(id));}
}
