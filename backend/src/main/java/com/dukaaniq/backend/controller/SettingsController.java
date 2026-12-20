package com.dukaaniq.backend.controller;
import com.dukaaniq.backend.entity.StoreSetting; import com.dukaaniq.backend.repository.StoreSettingRepository;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/settings") public class SettingsController {
 private final StoreSettingRepository repo; public SettingsController(StoreSettingRepository r){repo=r;}
 @GetMapping public StoreSetting get(){return repo.findById(1L).orElseGet(()->repo.save(new StoreSetting()));}
 @PutMapping public StoreSetting save(@RequestBody StoreSetting s){s.id=1L;return repo.save(s);}
}
