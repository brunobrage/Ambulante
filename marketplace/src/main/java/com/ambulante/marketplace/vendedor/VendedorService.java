package com.ambulante.marketplace.vendedor;

import com.ambulante.marketplace.user.User;
import com.ambulante.marketplace.user.UserRepository;
import com.ambulante.marketplace.vendedor.dto.VendedorRequest;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VendedorService {

    private final VendedorRepository repository;
    private final UserRepository userRepository;

    public Vendedor create(String email, VendedorRequest request) {

        User user = userRepository.findByEmail(email)
            .orElseThrow();

        Vendedor vendedor = new Vendedor();
        vendedor.setUser(user);
        vendedor.setNome(request.nome());
        vendedor.setLatitude(request.latitude());
        vendedor.setLongitude(request.longitude());

        return repository.save(vendedor);
    }

    public List<Vendedor> findAll() {
        return repository.findAll();
    }

    // 🔥 Busca por proximidade (Haversine)
    public List<Vendedor> findNearby(double lat, double lng, double radiusKm) {

        return repository.findAll().stream()
            .filter(v -> distance(lat, lng, v.getLatitude(), v.getLongitude()) <= radiusKm)
            .toList();
    }

    private double distance(double lat1, double lon1, double lat2, double lon2) {

        final int R = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }
}