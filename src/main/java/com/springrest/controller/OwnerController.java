package com.springrest.controller;

import com.springrest.dto.OwnerDTO;
import com.springrest.service.OwnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/owners")
@RequiredArgsConstructor
@RestController
public class OwnerController {
    private final OwnerService ownerService;


    @PostMapping
    public ResponseEntity<Integer> save(@RequestBody OwnerDTO ownerDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(ownerService.save(ownerDTO));
    }
    @GetMapping("/{ownerId}")
    public ResponseEntity<OwnerDTO> find(@PathVariable int ownerId){
        return ResponseEntity.status(HttpStatus.FOUND).body(ownerService.find(ownerId));
    }
    @DeleteMapping("/delete/{ownerId}")
    public ResponseEntity<Void> delete(@PathVariable int ownerId){
        ownerService.delete(ownerId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
