package com.galandnoah.prestavice.artisan.service;

import com.galandnoah.prestavice.artisan.dto.RegisterArtisanRequest;
import com.galandnoah.prestavice.artisan.dto.RegisterArtisanResponse;
import com.galandnoah.prestavice.artisan.dto.UpdateArtisanRequest;
import com.galandnoah.prestavice.artisan.entity.Artisan;
import com.galandnoah.prestavice.artisan.mapper.ArtisanMapper;
import com.galandnoah.prestavice.artisan.repository.ArtisanRepository;
import com.galandnoah.prestavice.auth.dto.RegisterRequest;
import com.galandnoah.prestavice.auth.entity.Role;
import com.galandnoah.prestavice.auth.entity.User;
import com.galandnoah.prestavice.auth.entity.UserRole;
import com.galandnoah.prestavice.auth.repository.RoleRepository;
import com.galandnoah.prestavice.auth.repository.UserRepository;
import com.galandnoah.prestavice.common.Response;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ArtisanService {
    private final ArtisanRepository artisanRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final RoleRepository roleRepository;

    //REGISTER
    @Transactional
    public Response<Object> register (RegisterArtisanRequest request)
    {
        log.info("Enregistrement d'un nouvel artisan");
        //We create user account
        RegisterRequest userRequest = request.getUser();


        if (userRepository.existsByEmail(userRequest.getEmail()))
        {
            log.warn("User with email already exist");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cette email est deja prise");
        }

        //Generate bcrypt password
        String hashedPassword = encoder.encode(userRequest.getPassword());

        //Define User instance, then set new value
        User user = User.builder()
                .lastname(userRequest.getLastname())
                .firstname(userRequest.getFirstname())
                .password(hashedPassword)
                .email(userRequest.getEmail())
                .isActive(true)
                .build();

        //Set default role to ROLE_USER
        Role userRole = roleRepository.findByName(UserRole.ROLE_USER)
                .orElseThrow(()-> new RuntimeException("Error: Role is not found"));

        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        user.setRoles(roles);

        if (userRequest.getRole() != null && userRequest.getRole() != UserRole.ROLE_USER)
        {
            Role role = roleRepository.findByName(userRequest.getRole())
                    .orElseThrow(()-> new RuntimeException("Error: Role is not found"));
            roles.add(role);
        }

        // save user
        User saved =    userRepository.save(user);


        //Now we create artisan account
        Artisan artisan = Artisan.builder()
                .user(user)
                .bio(request.getBio())
                .city(request.getCity())
                .phoneNumber(request.getPhoneNumber())
                .service(request.getService())
                .isCertified(false)
                .build();

        Artisan savedArtisan = artisanRepository.save(artisan);
        log.info("Artisan registered with success");

        User user_artisan = savedArtisan.getUser();

        RegisterArtisanResponse response =  RegisterArtisanResponse.builder()
                .lastname(user_artisan.getLastname())
                .firstname(user_artisan.getFirstname())
                .email(user_artisan.getEmail())
                .phoneNumber(savedArtisan.getPhoneNumber())
                .service(savedArtisan.getService())
                .city(savedArtisan.getCity())
                .bio(savedArtisan.getBio())
                .id(savedArtisan.getId())
                .isCertified(savedArtisan.getIsCertified())
                .build();

        return Response.builder()
                .data(response)
                .responseCode(201)
                .responseMessage("SUCCESS")
                .build();
    }

    //GET ARTISAN BY CITY AND SERVICE
    public Response<List<RegisterArtisanResponse>> getArtisanByCityAndService(String city, String service)
    {
        return Response.<List<RegisterArtisanResponse>>builder()
                .responseMessage("SUCCESS")
                .responseCode(200)
                .data(
                        artisanRepository.findByCityAndService(city, service)
                                .stream()
                                .map(ArtisanMapper::toResponse)
                                .toList()
                )
                .build();
    }

    //GET ARTISAN BY ID
    public Response<RegisterArtisanResponse> getArtisanById(UUID id)
    {
        Artisan artisan = artisanRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Artisan Not Found"));

        return Response.<RegisterArtisanResponse>builder()
                .data(ArtisanMapper.toResponse(artisan))
                .responseCode(200)
                .responseMessage("SUCCESS")
                .build();
    }


    public Response<List<RegisterArtisanResponse>> getAllArtisan()
    {
        return Response.<List<RegisterArtisanResponse>>builder()
                .responseMessage("SUCCESS")
                .responseCode(200)
                .data(
                        artisanRepository.findAll()
                                .stream()
                                .map(ArtisanMapper::toResponse)
                                .toList()
                )
                .build();
    }

    // UPDATE ARTISAN
    @Transactional
    public Response<RegisterArtisanResponse> update(UUID id, UpdateArtisanRequest request) {
        log.info("Mise à jour de l'artisan {}", id);

        Artisan artisan = artisanRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Artisan Not Found"));

        if (request.getPhoneNumber() != null) {
            artisan.setPhoneNumber(request.getPhoneNumber());
        }
        if (request.getCity() != null) {
            artisan.setCity(request.getCity());
        }
        if (request.getService() != null) {
            artisan.setService(request.getService());
        }
        if (request.getBio() != null) {
            artisan.setBio(request.getBio());
        }

        Artisan updated = artisanRepository.save(artisan);
        log.info("Artisan {} mis à jour avec succès", id);

        return Response.<RegisterArtisanResponse>builder()
                .responseCode(HttpStatus.OK.value())
                .responseMessage("SUCCESS")
                .data(ArtisanMapper.toResponse(updated))
                .build();
    }

    // DELETE ARTISAN
    public void delete(UUID id) {
        if (!artisanRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Artisan Not Found");
        }
        artisanRepository.deleteById(id);
        log.info("Artisan {} supprimé", id);
    }
}
