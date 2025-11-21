package ro.acs.ase.hotelbooking.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.acs.ase.hotelbooking.dto.request.CreateClientRequest;
import ro.acs.ase.hotelbooking.dto.response.ClientResponse;
import ro.acs.ase.hotelbooking.entity.Client;
import ro.acs.ase.hotelbooking.repository.ClientRepository;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
@CrossOrigin
public class ClientController {

    private final ClientRepository clientRepository;

    @PostMapping
    public ResponseEntity<ClientResponse> createClient(
            @Valid @RequestBody CreateClientRequest request) {

        Client client = Client.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .build();

        Client saved = clientRepository.save(client);

        return ResponseEntity.ok(
                ClientResponse.builder()
                        .id(saved.getId())
                        .firstName(saved.getFirstName())
                        .lastName(saved.getLastName())
                        .email(saved.getEmail())
                        .phone(saved.getPhone())
                        .build()
        );
    }
}
