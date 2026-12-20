package com.dukaaniq.backend.controller;
import com.dukaaniq.backend.dto.SaleRequest; import com.dukaaniq.backend.entity.Sale; import com.dukaaniq.backend.repository.SaleRepository; import com.dukaaniq.backend.service.SaleService;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException; import java.util.List;
@RestController @RequestMapping("/api/sales") public class SalesController {
 private final SaleRepository repo; private final SaleService service;
 public SalesController(SaleRepository r,SaleService s){repo=r;service=s;}
 @GetMapping public List<Sale> all(){return repo.findAllByOrderByCreatedAtDesc();}
 @GetMapping("/{id}") public Sale one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Sale not found"));}
 @PostMapping public Sale create(@RequestBody SaleRequest request){try{return service.create(request);}catch(IllegalArgumentException e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,e.getMessage());}}
}
