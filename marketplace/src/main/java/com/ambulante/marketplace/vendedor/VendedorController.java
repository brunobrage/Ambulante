package com.ambulante.marketplace.vendedor;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.ambulante.marketplace.vendedor.dto.VendedorRequest;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/vendedor")
@RequiredArgsConstructor
public class VendedorController {

    private final VendedorRepository vendedorRepository;
    private final VendedorService service;

    @PostMapping
    public Vendedor create(Authentication auth,
                           @RequestBody VendedorRequest request) {

        return service.create(auth.getName(), request);
    }

    @GetMapping
    public List<Vendedor> listar() {
        return vendedorRepository.findAll();
    }
    

    @GetMapping("/nearby")
    public List<Vendedor> nearby(
        @RequestParam double lat,
        @RequestParam double lng,
        @RequestParam(defaultValue = "10") double radius
    ) {
        return service.findNearby(lat, lng, radius);
    }

    @GetMapping("/debug")
public Object debug(Authentication auth) {
    return auth.getAuthorities();
}
}
